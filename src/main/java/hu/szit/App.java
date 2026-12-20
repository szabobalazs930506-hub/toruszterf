/*
 * File: App.java
 * Author: Szabó Balázs
 * Copyright: 2026, Szabó Balázs
 * Group: 2026/27 SZOFT II/E
 * Date: 2026-12-20
 * Github: https://github.com/szabobalazs930506-hub/
 * Licenc: MIT
 */

package hu.szit;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final String AUTHOR = "Szabó Balázs";
    private final String GROUP = "2026/27 SZOFT II/E";
    private final String DATE = "2026-12-20";

    @Override
    public void start(Stage stage) {
        Label descLabel = new Label("Feladat 0319: Tórusz térfogatának kiszámítása a generáló kör sugara (r) és a forgástengelytől mért távolság (R) alapján.");
        descLabel.setWrapText(true);
        descLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        Label rLabel = new Label("Generáló kör sugara (r):");
        TextField rField = new TextField();
        rField.setPromptText("pl. 3");

        Label bigRLabel = new Label("Kör középpontjának távolsága (R):");
        TextField bigRField = new TextField();
        bigRField.setPromptText("pl. 5");

        Label resultLabel = new Label("Térfogat (V): -");
        resultLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Button calcButton = new Button("Számítás");
        calcButton.setOnAction(e -> {
            try {
                double r = Double.parseDouble(rField.getText().replace(",", ".").trim());
                double bigR = Double.parseDouble(bigRField.getText().replace(",", ".").trim());

                if (r <= 0 || bigR <= 0) {
                    showError("Hiba", "A sugárnak és a távolságnak pozitív számnak kell lennie!");
                    return;
                }

                double volume = 2 * Math.pow(Math.PI, 2) * bigR * Math.pow(r, 2);
                resultLabel.setText(String.format("Térfogat (V): %.2f", volume));
            } catch (NumberFormatException ex) {
                showError("Hibás bevitel", "Kérem, érvényes számokat adjon meg!");
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(rLabel, 0, 0);
        grid.add(rField, 1, 0);
        grid.add(bigRLabel, 0, 1);
        grid.add(bigRField, 1, 1);
        grid.add(calcButton, 1, 2);

        Button aboutButton = new Button("Névjegy");
        aboutButton.setOnAction(e -> showAboutDialog());

        Button exitButton = new Button("Kilépés");
        exitButton.setOnAction(e -> Platform.exit());

        HBox bottomButtons = new HBox(15, aboutButton, exitButton);
        bottomButtons.setAlignment(Pos.CENTER_RIGHT);

        VBox root = new VBox(15, descLabel, grid, resultLabel, bottomButtons);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 480, 300);
        stage.setTitle("Feladat 0319 - Tórusz térfogata (toruszterf)");
        stage.setScene(scene);
        stage.show();
    }

    private void showAboutDialog() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Feladat 0319 - Tórusz térfogata");
        alert.setContentText(
            "Készítő: " + AUTHOR + "\n" +
            "Csoport: " + GROUP + "\n" +
            "Készítés dátuma: " + DATE + "\n" +
            "Verzió: 1.0"
        );
        alert.showAndWait();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
