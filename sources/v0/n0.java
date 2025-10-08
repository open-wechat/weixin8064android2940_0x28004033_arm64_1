package v0;

/* loaded from: classes12.dex */
public final class n0 implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f377536a;

    /* renamed from: b, reason: collision with root package name */
    public final int f377537b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f377538c;

    public n0(int i16, int i17, g0 easing) {
        kotlin.jvm.internal.o.g(easing, "easing");
        this.f377536a = i16;
        this.f377537b = i17;
        this.f377538c = easing;
    }

    @Override // v0.o
    public q3 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        return new y3(this);
    }

    @Override // v0.k0
    public float b(long j16, float f16, float f17, float f18) {
        long jG = ji5.p.g((j16 / 1000000) - this.f377537b, 0L, this.f377536a);
        if (jG < 0) {
            return 0.0f;
        }
        if (jG == 0) {
            return f18;
        }
        return (e(jG * 1000000, f16, f17, f18) - e((jG - 1) * 1000000, f16, f17, f18)) * 1000.0f;
    }

    @Override // v0.k0
    public long c(float f16, float f17, float f18) {
        return (this.f377537b + this.f377536a) * 1000000;
    }

    @Override // v0.k0
    public float d(float f16, float f17, float f18) {
        return b(c(f16, f17, f18), f16, f17, f18);
    }

    @Override // v0.k0
    public float e(long j16, float f16, float f17, float f18) {
        long j17 = (j16 / 1000000) - this.f377537b;
        int i16 = this.f377536a;
        float fA = this.f377538c.a(ji5.p.e(i16 == 0 ? 1.0f : ji5.p.g(j17, 0L, i16) / i16, 0.0f, 1.0f));
        v2 v2Var = p3.f377572a;
        return (f16 * (1 - fA)) + (f17 * fA);
    }
}
