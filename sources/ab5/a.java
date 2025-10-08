package ab5;

/* loaded from: classes10.dex */
public abstract class a {
    public static final float a(float f16, int i16) {
        if (Float.isNaN(f16)) {
            return f16;
        }
        double dPow = Math.pow(10.0d, i16);
        return (float) (Math.rint(f16 * dPow) / dPow);
    }
}
