package h1;

public class H1_main {
    public static void main(String[] args) {

        double guthaben = -100.0;
        double monEingang = 200.0;

        int rating = -2;

        boolean warnhinweis = false;
        boolean negative = false;

        if (guthaben < 0) negative = true;

        if (guthaben > 0) rating += 3;

        if (guthaben == 0) rating += 2;

        if (guthaben < 0 && monEingang >= -guthaben) rating += 1;

        if (guthaben < 0 && monEingang < -guthaben) rating -= 1;

        if (guthaben < 0 && monEingang < -guthaben && rating < 0) warnhinweis = true;

        System.out.println("rating " + rating);
        System.out.println("guthaben " + guthaben);
        System.out.println("monEingang " + monEingang);
        System.out.println("warnhinweis " + warnhinweis);
        System.out.println("negative " + negative);
    }
}
