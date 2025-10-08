package dq;

/* loaded from: classes10.dex */
public final class h1 extends t0 {

    /* renamed from: d, reason: collision with root package name */
    public final v f215358d;

    /* renamed from: e, reason: collision with root package name */
    public f1 f215359e;

    public h1(v introInfo) {
        kotlin.jvm.internal.o.g(introInfo, "introInfo");
        this.f215358d = introInfo;
        this.f215359e = new f1(introInfo);
    }

    @Override // dq.t0
    public k0 a() {
        return new f1(this.f215358d);
    }

    @Override // dq.t0
    public k0 b() {
        return this.f215359e;
    }

    @Override // dq.t0
    public void f(k0 k0Var) {
        f1 f1Var = (f1) k0Var;
        kotlin.jvm.internal.o.g(f1Var, "<set-?>");
        this.f215359e = f1Var;
    }
}
