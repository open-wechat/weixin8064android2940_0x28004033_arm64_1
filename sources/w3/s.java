package w3;

/* loaded from: classes12.dex */
public final class s {

    /* renamed from: k, reason: collision with root package name */
    public static final s f388729k;

    /* renamed from: a, reason: collision with root package name */
    public final float f388730a;

    /* renamed from: b, reason: collision with root package name */
    public final float f388731b;

    /* renamed from: c, reason: collision with root package name */
    public final float f388732c;

    /* renamed from: d, reason: collision with root package name */
    public final float f388733d;

    /* renamed from: e, reason: collision with root package name */
    public final float f388734e;

    /* renamed from: f, reason: collision with root package name */
    public final float f388735f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f388736g;

    /* renamed from: h, reason: collision with root package name */
    public final float f388737h;

    /* renamed from: i, reason: collision with root package name */
    public final float f388738i;

    /* renamed from: j, reason: collision with root package name */
    public final float f388739j;

    static {
        float f16;
        float f17;
        float[] fArr = b.f388699c;
        float fC = (float) ((b.c(50.0f) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f388697a;
        float f18 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f19 = fArr3[0] * f18;
        float f26 = fArr[1];
        float f27 = f19 + (fArr3[1] * f26);
        float f28 = fArr[2];
        float f29 = f27 + (fArr3[2] * f28);
        float[] fArr4 = fArr2[1];
        float f36 = (fArr4[0] * f18) + (fArr4[1] * f26) + (fArr4[2] * f28);
        float[] fArr5 = fArr2[2];
        float f37 = (f18 * fArr5[0]) + (f26 * fArr5[1]) + (f28 * fArr5[2]);
        if (1.0f >= 0.9d) {
            f16 = 0.100000046f;
            f17 = 0.59f;
        } else {
            f16 = 0.12999998f;
            f17 = 0.525f;
        }
        float f38 = f17 + f16;
        float fExp = (1.0f - (((float) Math.exp(((-fC) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d16 = fExp;
        if (d16 > 1.0d) {
            fExp = 1.0f;
        } else if (d16 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f29) * fExp) + 1.0f) - fExp, (((100.0f / f36) * fExp) + 1.0f) - fExp, (((100.0f / f37) * fExp) + 1.0f) - fExp};
        float f39 = 1.0f / ((5.0f * fC) + 1.0f);
        float f46 = f39 * f39 * f39 * f39;
        float f47 = 1.0f - f46;
        float fCbrt = (0.1f * f47 * f47 * ((float) Math.cbrt(fC * 5.0d))) + (f46 * fC);
        float fC2 = b.c(50.0f) / fArr[1];
        double d17 = fC2;
        float fSqrt = ((float) Math.sqrt(d17)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d17, 0.2d));
        float fPow2 = (float) Math.pow(((fArr6[2] * fCbrt) * f37) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * fCbrt) * f29) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * fCbrt) * f36) / 100.0d, 0.42d), fPow2};
        float f48 = fArr7[0];
        float f49 = fArr7[1];
        f388729k = new s(fC2, ((((f48 * 400.0f) / (f48 + 27.13f)) * 2.0f) + ((f49 * 400.0f) / (f49 + 27.13f)) + (((400.0f * fPow2) / (fPow2 + 27.13f)) * 0.05f)) * fPow, fPow, fPow, f38, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public s(float f16, float f17, float f18, float f19, float f26, float f27, float[] fArr, float f28, float f29, float f36) {
        this.f388735f = f16;
        this.f388730a = f17;
        this.f388731b = f18;
        this.f388732c = f19;
        this.f388733d = f26;
        this.f388734e = f27;
        this.f388736g = fArr;
        this.f388737h = f28;
        this.f388738i = f29;
        this.f388739j = f36;
    }
}
