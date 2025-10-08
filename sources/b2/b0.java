package b2;

/* loaded from: classes12.dex */
public final class b0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String name, int i16) {
        super(name, c.f11147b, i16, null);
        kotlin.jvm.internal.o.g(name, "name");
        int i17 = c.f11150e;
    }

    @Override // b2.d
    public float[] a(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        v16[0] = f(v16[0]);
        v16[1] = f(v16[1]);
        v16[2] = f(v16[2]);
        return v16;
    }

    @Override // b2.d
    public float b(int i16) {
        return 2.0f;
    }

    @Override // b2.d
    public float c(int i16) {
        return -2.0f;
    }

    @Override // b2.d
    public float[] e(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        v16[0] = f(v16[0]);
        v16[1] = f(v16[1]);
        v16[2] = f(v16[2]);
        return v16;
    }

    public final float f(float f16) {
        return ji5.p.e(f16, -2.0f, 2.0f);
    }
}
