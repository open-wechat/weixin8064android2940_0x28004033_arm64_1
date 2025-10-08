package dq;

/* loaded from: classes10.dex */
public final class c1 extends t0 {

    /* renamed from: d, reason: collision with root package name */
    public final h f215317d;

    /* renamed from: e, reason: collision with root package name */
    public b1 f215318e;

    public c1(h config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f215317d = config;
        this.f215318e = new b1(config.f215355s);
    }

    @Override // dq.t0
    public k0 a() {
        return new b1(this.f215317d.f215355s);
    }

    @Override // dq.t0
    public k0 b() {
        return this.f215318e;
    }

    @Override // dq.t0
    public void f(k0 k0Var) {
        b1 b1Var = (b1) k0Var;
        kotlin.jvm.internal.o.g(b1Var, "<set-?>");
        this.f215318e = b1Var;
    }
}
