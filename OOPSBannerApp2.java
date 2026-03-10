public class OOPSBannerApp2 {
    public static void main(String[] args) {
        String[] lines = new String[5];
        // Row 1
        lines[0] = String.join(" ", "*****", "*****", "****", " ****");
        // Row 2
        lines[1] = String.join(" ", "*   *", "*   *", "*   *", "*    ");
        // Row 3
        lines[2] = String.join(" ", "*   *", "*   *", "****", " ****");
        // Row 4
        lines[3] = String.join(" ", "*   *", "*   *", "*", "       *");
        // Row 5
        lines[4] = String.join(" ", "*****", "*****", "*", "    ****");
        for (String line : lines) {
            System.out.println(line);
        }
    }
}