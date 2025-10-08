package dq;

/* loaded from: classes10.dex */
public final class i1 extends t0 {

    /* renamed from: d, reason: collision with root package name */
    public final u f215365d;

    /* renamed from: e, reason: collision with root package name */
    public e1 f215366e;

    public i1(u setInfo) {
        kotlin.jvm.internal.o.g(setInfo, "setInfo");
        this.f215365d = setInfo;
        this.f215366e = new e1(setInfo, true);
    }

    @Override // dq.t0
    public k0 a() {
        return new e1(this.f215365d, false);
    }

    @Override // dq.t0
    public k0 b() {
        return this.f215366e;
    }

    @Override // dq.t0
    public void f(k0 k0Var) {
        e1 e1Var = (e1) k0Var;
        kotlin.jvm.internal.o.g(e1Var, "<set-?>");
        this.f215366e = e1Var;
    }
}
