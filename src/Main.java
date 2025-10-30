import java.util.Scanner;

public class Main {

    // 🔹 Fungsi yang akan dicari akarnya: F(x) = x^2 + x - 2
    private static double fungsi(double x) {
        return Math.pow(x, 2) + x - 2;
    }

    // 🔹 Proses iterasi Metode Secant
    private static double hitungAkar(double x0, double x1, double toleransi, int maxIterasi) {
        double x2 = 0;
        int iterasi = 0;

        System.out.println("Iterasi\t\t x0\t\t x1\t\t x2\t\t f(x2)");
        System.out.println("-------------------------------------------------------------");

        while (iterasi < maxIterasi) {
            double fx0 = fungsi(x0);
            double fx1 = fungsi(x1);

            // Hindari pembagian dengan nol
            if (fx1 - fx0 == 0) {
                System.out.println("⚠ Pembagian dengan nol! Iterasi dihentikan.");
                break;
            }

            // Rumus Metode Secant
            x2 = x1 - fx1 * ((x1 - x0) / (fx1 - fx0));

            // Tampilkan hasil iterasi
            System.out.printf("%d\t\t %.6f\t %.6f\t %.6f\t %.6f%n",
                    (iterasi + 1), x0, x1, x2, fungsi(x2));

            // Cek konvergensi
            if (Math.abs(fungsi(x2)) <= toleransi) {
                break;
            }

            // Update nilai untuk iterasi berikutnya
            x0 = x1;
            x1 = x2;
            iterasi++;
        }

        System.out.println("-------------------------------------------------------------");
        System.out.println("Diperoleh setelah " + (iterasi + 1) + " iterasi");
        return x2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== METODE SECANT - PENCARIAN AKAR PERSAMAAN NON-LINIER ===\n");

        // Input nilai awal
        System.out.print("Masukkan nilai x0: ");
        double x0 = input.nextDouble();

        System.out.print("Masukkan nilai x1: ");
        double x1 = input.nextDouble();

        System.out.print("Masukkan toleransi: ");
        double toleransi = input.nextDouble();

        System.out.print("Masukkan jumlah iterasi maksimum: ");
        int maxIterasi = input.nextInt();

        System.out.println();

        // Jalankan proses secant
        double akar = hitungAkar(x0, x1, toleransi, maxIterasi);

        System.out.printf("\nAkar hampiran: %.6f%n", akar);

        input.close();
    }
}
