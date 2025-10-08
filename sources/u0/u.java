package u0;

/* loaded from: classes12.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f368660a = {0.80405736f, 0.026893456f, 0.04586542f, 0.3188387f, 0.9319606f, 0.26299807f, -0.11419419f, 0.05105356f, 0.83999807f};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f368661b = {1.2485008f, -0.032856926f, -0.057883114f, -0.48331892f, 1.1044513f, -0.3194066f, 0.19910365f, -0.07159331f, 1.202023f};

    public static final float a(int i16, float f16, float f17, float f18, float[] fArr) {
        return (f16 * fArr[i16]) + (f17 * fArr[i16 + 3]) + (f18 * fArr[i16 + 6]);
    }
}
