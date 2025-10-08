package dq;

/* loaded from: classes10.dex */
public final class f extends t0 {

    /* renamed from: d, reason: collision with root package name */
    public final h f215329d;

    /* renamed from: e, reason: collision with root package name */
    public e f215330e;

    public f(h config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f215329d = config;
        this.f215330e = new e(config.f215342f, config.f215341e);
    }

    @Override // dq.t0
    public k0 a() {
        h hVar = this.f215329d;
        return new e(hVar.f215342f, hVar.f215341e);
    }

    @Override // dq.t0
    public k0 b() {
        return this.f215330e;
    }

    @Override // dq.t0
    public void f(k0 k0Var) {
        e eVar = (e) k0Var;
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.f215330e = eVar;
    }
}
