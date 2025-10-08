package b2;

/* loaded from: classes12.dex */
public final class n extends d {

    /* renamed from: d, reason: collision with root package name */
    public static final float[] f11189d;

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f11190e;

    /* renamed from: f, reason: collision with root package name */
    public static final float[] f11191f;

    /* renamed from: g, reason: collision with root package name */
    public static final float[] f11192g;

    static {
        float[] fArrF = e.f(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, e.b(b.f11144b.f11145a, new float[]{0.34567f / 0.3585f, 1.0f, ((1.0f - 0.34567f) - 0.3585f) / 0.3585f}, new float[]{0.31271f / 0.32902f, 1.0f, ((1.0f - 0.31271f) - 0.32902f) / 0.32902f}));
        f11189d = fArrF;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f11190e = fArr;
        f11191f = e.e(fArrF);
        f11192g = e.e(fArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String name, int i16) {
        super(name, c.f11148c, i16, null);
        kotlin.jvm.internal.o.g(name, "name");
        int i17 = c.f11150e;
    }

    @Override // b2.d
    public float[] a(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        e.h(f11189d, v16);
        double d16 = 0.33333334f;
        v16[0] = Math.signum(v16[0]) * ((float) Math.pow(Math.abs(v16[0]), d16));
        v16[1] = Math.signum(v16[1]) * ((float) Math.pow(Math.abs(v16[1]), d16));
        v16[2] = Math.signum(v16[2]) * ((float) Math.pow(Math.abs(v16[2]), d16));
        e.h(f11190e, v16);
        return v16;
    }

    @Override // b2.d
    public float b(int i16) {
        return i16 == 0 ? 1.0f : 0.5f;
    }

    @Override // b2.d
    public float c(int i16) {
        return i16 == 0 ? 0.0f : -0.5f;
    }

    @Override // b2.d
    public float[] e(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        v16[0] = ji5.p.e(v16[0], 0.0f, 1.0f);
        v16[1] = ji5.p.e(v16[1], -0.5f, 0.5f);
        v16[2] = ji5.p.e(v16[2], -0.5f, 0.5f);
        e.h(f11192g, v16);
        float f16 = v16[0];
        v16[0] = f16 * f16 * f16;
        float f17 = v16[1];
        v16[1] = f17 * f17 * f17;
        float f18 = v16[2];
        v16[2] = f18 * f18 * f18;
        e.h(f11191f, v16);
        return v16;
    }
}
