package v0;

/* loaded from: classes12.dex */
public final class c4 implements q3 {

    /* renamed from: a */
    public final /* synthetic */ y3 f377400a;

    public c4(float f16, float f17, v vVar) {
        this.f377400a = new y3(vVar != null ? new r3(vVar, f16, f17) : new s3(f16, f17));
    }

    @Override // v0.q3
    public boolean a() {
        this.f377400a.getClass();
        return false;
    }

    @Override // v0.q3
    public v b(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return this.f377400a.b(initialValue, targetValue, initialVelocity);
    }

    @Override // v0.q3
    public v e(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return this.f377400a.e(j16, initialValue, targetValue, initialVelocity);
    }

    @Override // v0.q3
    public long f(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return this.f377400a.f(initialValue, targetValue, initialVelocity);
    }

    @Override // v0.q3
    public v g(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return this.f377400a.g(j16, initialValue, targetValue, initialVelocity);
    }
}
