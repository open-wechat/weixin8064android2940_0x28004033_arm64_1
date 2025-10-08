package nz4;

/* loaded from: classes13.dex */
public final class d0 implements i00.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f315648a;

    public d0(i0 i0Var) {
        this.f315648a = i0Var;
    }

    @Override // i00.a
    public void a(long j16, long j17) {
        ah0.v.V(new c0(j17, j16, this.f315648a));
    }

    @Override // i00.a
    public void b(int i16, int i17, String errMsg, boolean z16) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        ah0.v.V(new b0(this.f315648a, i16, i17, errMsg));
    }

    @Override // i00.a
    public void c() {
    }

    @Override // i00.a
    public void f() {
    }
}
