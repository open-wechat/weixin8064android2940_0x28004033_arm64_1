package q2;

/* loaded from: classes12.dex */
public final class i1 implements di5.a, s1, p2.e {

    /* renamed from: h, reason: collision with root package name */
    public static final p2.e f332400h = new f1();

    /* renamed from: d, reason: collision with root package name */
    public j1 f332401d;

    /* renamed from: e, reason: collision with root package name */
    public final p2.b f332402e;

    /* renamed from: f, reason: collision with root package name */
    public final k1.i f332403f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f332404g;

    public i1(j1 provider, p2.b modifier) {
        kotlin.jvm.internal.o.g(provider, "provider");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        this.f332401d = provider;
        this.f332402e = modifier;
        this.f332403f = new k1.i(new p2.a[16], 0);
    }

    @Override // p2.e
    public Object a(p2.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<this>");
        this.f332403f.b(aVar);
        p2.d dVarD = this.f332401d.d(aVar);
        return dVarD == null ? aVar.f323711a.invoke() : dVarD.getValue();
    }

    public final void d() {
        if (this.f332404g) {
            this.f332403f.e();
            q0.a(this.f332401d.f332407d).getSnapshotObserver().a(this, g1.f332395d, new h1(this));
        }
    }

    @Override // di5.a
    public Object invoke() {
        d();
        return oh5.f0.f319900a;
    }

    @Override // q2.s1
    public boolean isValid() {
        return this.f332404g;
    }
}
