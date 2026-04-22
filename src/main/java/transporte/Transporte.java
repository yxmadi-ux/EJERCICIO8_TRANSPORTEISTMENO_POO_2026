/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package transporte;

/**
 *
 * @author Elia
 */
public class Transporte {
    public static void main(String[] args) {

        CamionIstmeno camion = new CamionIstmeno(101, 10);

        camion.precioTehuantepec = 50;
        camion.precioSalinaCruz = 80;

        camion.abordar("Aneth", "Tehuantepec");
        camion.abordar("Brandon", "Tehuantepec");
        camion.abordar("Alexis", "Tehuantepec");
        camion.abordar("Marta", "Tehuantepec");

        camion.abordar("Sixto", "Salina Cruz");
        camion.abordar("Luz", "Salina Cruz");
        camion.abordar("Madi", "Salina Cruz");
        camion.abordar("Yasiri", "Salina Cruz");
        camion.abordar("Paulina", "Salina Cruz");

        camion.mostrarResumen();

        System.out.println("Total recaudado: $" + camion.calcularIngresos());
    }
}
