package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculadoraController {

    @FXML
    private TextField txtDisplay;

    private double numero1 = 0;
    private String operador = "";
    private boolean novoNumero = true;

    @FXML
    private void handleNumero(javafx.event.ActionEvent event) {
        String valor = ((Button) event.getSource()).getText();
        if (novoNumero) {
            txtDisplay.setText(valor);
            novoNumero = false;
        } else {
            txtDisplay.setText(txtDisplay.getText() + valor);
        }
    }

    @FXML
    private void handleOperador(javafx.event.ActionEvent event) {
        String op = ((Button) event.getSource()).getText();
        try {
            numero1 = Double.parseDouble(txtDisplay.getText());
        } catch (NumberFormatException e) {
            numero1 = 0;
        }
        operador = op;
        novoNumero = true;
    }

    @FXML
    private void handleIgual() {
        double resultado = 0;
        double numero2 = 0;
        try {
            numero2 = Double.parseDouble(txtDisplay.getText());
        } catch (NumberFormatException e) {
            numero2 = 0;
        }

        switch (operador) {
            case "+": resultado = numero1 + numero2; break;
            case "-": resultado = numero1 - numero2; break;
            case "*": resultado = numero1 * numero2; break;
            case "/":
                if (numero2 == 0) {
                    txtDisplay.setText("Erro");
                    novoNumero = true;
                    return;
                }
                resultado = numero1 / numero2; break;
        }

        txtDisplay.setText(String.valueOf(resultado));
        novoNumero = true;
    }

    @FXML
    private void handleLimpar() {
        txtDisplay.clear();
        numero1 = 0;
        operador = "";
        novoNumero = true;
    }
}
