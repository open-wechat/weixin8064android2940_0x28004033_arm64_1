package w3;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f388697a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b, reason: collision with root package name */
    public static final float[][] f388698b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c, reason: collision with root package name */
    public static final float[] f388699c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d, reason: collision with root package name */
    public static final float[][] f388700d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    public static int a(float f16) {
        if (f16 < 1.0f) {
            return -16777216;
        }
        if (f16 > 99.0f) {
            return -1;
        }
        float f17 = (f16 + 16.0f) / 116.0f;
        float f18 = (f16 > 8.0f ? 1 : (f16 == 8.0f ? 0 : -1)) > 0 ? f17 * f17 * f17 : f16 / 903.2963f;
        float f19 = f17 * f17 * f17;
        boolean z16 = f19 > 0.008856452f;
        float f26 = z16 ? f19 : ((f17 * 116.0f) - 16.0f) / 903.2963f;
        if (!z16) {
            f19 = ((f17 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f388699c;
        return x3.b.b(f26 * fArr[0], f18 * fArr[1], f19 * fArr[2]);
    }

    public static float b(int i16) {
        float f16 = i16 / 255.0f;
        return (f16 <= 0.04045f ? f16 / 12.92f : (float) Math.pow((f16 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static float c(float f16) {
        return (f16 > 8.0f ? (float) Math.pow((f16 + 16.0d) / 116.0d, 3.0d) : f16 / 903.2963f) * 100.0f;
    }
}
