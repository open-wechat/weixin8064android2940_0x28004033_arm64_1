package dq;

/* loaded from: classes10.dex */
public final class d extends t0 {

    /* renamed from: d, reason: collision with root package name */
    public final h f215319d;

    /* renamed from: e, reason: collision with root package name */
    public c f215320e;

    public d(h config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f215319d = config;
        this.f215320e = new c(config.f215344h);
    }

    @Override // dq.t0
    public k0 a() {
        return new c(this.f215319d.f215344h);
    }

    @Override // dq.t0
    public k0 b() {
        return this.f215320e;
    }

    @Override // dq.t0
    public void f(k0 k0Var) {
        c cVar = (c) k0Var;
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.f215320e = cVar;
    }
}
