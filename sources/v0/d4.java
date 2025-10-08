package v0;

/* loaded from: classes12.dex */
public final class d4 implements w3 {

    /* renamed from: a */
    public final int f377418a;

    /* renamed from: b */
    public final int f377419b;

    /* renamed from: c */
    public final y3 f377420c;

    public d4(int i16, int i17, g0 easing) {
        kotlin.jvm.internal.o.g(easing, "easing");
        this.f377418a = i16;
        this.f377419b = i17;
        this.f377420c = new y3(new n0(i16, i17, easing));
    }

    @Override // v0.q3
    public boolean a() {
        return false;
    }

    @Override // v0.q3
    public v b(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return e(f(initialValue, targetValue, initialVelocity), initialValue, targetValue, initialVelocity);
    }

    @Override // v0.w3
    public int c() {
        return this.f377419b;
    }

    @Override // v0.w3
    public int d() {
        return this.f377418a;
    }

    @Override // v0.q3
    public v e(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return this.f377420c.e(j16, initialValue, targetValue, initialVelocity);
    }

    @Override // v0.q3
    public long f(v vVar, v vVar2, v vVar3) {
        return v3.a(this, vVar, vVar2, vVar3);
    }

    @Override // v0.q3
    public v g(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return this.f377420c.g(j16, initialValue, targetValue, initialVelocity);
    }
}
