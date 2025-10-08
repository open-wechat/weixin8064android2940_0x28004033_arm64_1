package qo4;

/* loaded from: classes11.dex */
public abstract class j2 {
    public static double a(double d16, double d17, double d18, double d19) {
        double d26 = (d16 * 3.141592653589793d) / 180.0d;
        double d27 = (d18 * 3.141592653589793d) / 180.0d;
        return Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((d26 - d27) / 2.0d), 2.0d) + ((Math.cos(d26) * Math.cos(d27)) * Math.pow(Math.sin((((d17 - d19) * 3.141592653589793d) / 180.0d) / 2.0d), 2.0d)))) * 2.0d) * 6378137.0d) * 10000.0d) / 10000;
    }
}
