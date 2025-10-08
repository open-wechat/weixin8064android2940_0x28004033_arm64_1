package b2;

/* loaded from: classes12.dex */
public final class m extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String name, int i16) {
        super(name, c.f11148c, i16, null);
        kotlin.jvm.internal.o.g(name, "name");
        int i17 = c.f11150e;
    }

    @Override // b2.d
    public float[] a(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        float f16 = v16[0];
        float[] fArr = l.f11188e;
        float f17 = f16 / fArr[0];
        float f18 = v16[1] / fArr[1];
        float f19 = v16[2] / fArr[2];
        float fPow = f17 > 0.008856452f ? (float) Math.pow(f17, 0.33333334f) : (f17 * 7.787037f) + 0.13793103f;
        float fPow2 = f18 > 0.008856452f ? (float) Math.pow(f18, 0.33333334f) : (f18 * 7.787037f) + 0.13793103f;
        float fPow3 = f19 > 0.008856452f ? (float) Math.pow(f19, 0.33333334f) : (f19 * 7.787037f) + 0.13793103f;
        v16[0] = ji5.p.e((116.0f * fPow2) - 16.0f, 0.0f, 100.0f);
        v16[1] = ji5.p.e((fPow - fPow2) * 500.0f, -128.0f, 128.0f);
        v16[2] = ji5.p.e((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f);
        return v16;
    }

    @Override // b2.d
    public float b(int i16) {
        return i16 == 0 ? 100.0f : 128.0f;
    }

    @Override // b2.d
    public float c(int i16) {
        return i16 == 0 ? 0.0f : -128.0f;
    }

    @Override // b2.d
    public float[] e(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        v16[0] = ji5.p.e(v16[0], 0.0f, 100.0f);
        v16[1] = ji5.p.e(v16[1], -128.0f, 128.0f);
        float fE = ji5.p.e(v16[2], -128.0f, 128.0f);
        v16[2] = fE;
        float f16 = (v16[0] + 16.0f) / 116.0f;
        float f17 = (v16[1] * 0.002f) + f16;
        float f18 = f16 - (fE * 0.005f);
        float f19 = f17 > 0.20689656f ? f17 * f17 * f17 : (f17 - 0.13793103f) * 0.12841855f;
        float f26 = f16 > 0.20689656f ? f16 * f16 * f16 : (f16 - 0.13793103f) * 0.12841855f;
        float f27 = f18 > 0.20689656f ? f18 * f18 * f18 : (f18 - 0.13793103f) * 0.12841855f;
        float[] fArr = l.f11188e;
        v16[0] = f19 * fArr[0];
        v16[1] = f26 * fArr[1];
        v16[2] = f27 * fArr[2];
        return v16;
    }
}
