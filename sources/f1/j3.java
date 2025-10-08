package f1;

/* loaded from: classes12.dex */
public final class j3 implements j1.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final f5 f225122d;

    /* renamed from: e, reason: collision with root package name */
    public l3 f225123e;

    /* renamed from: f, reason: collision with root package name */
    public final o2.s0 f225124f;

    /* renamed from: g, reason: collision with root package name */
    public final v1.t f225125g;

    /* renamed from: h, reason: collision with root package name */
    public v1.t f225126h;

    /* renamed from: i, reason: collision with root package name */
    public v1.t f225127i;

    public j3(f5 state) {
        kotlin.jvm.internal.o.g(state, "state");
        this.f225122d = state;
        this.f225124f = new g3(this);
        v1.p pVar = v1.p.f377778d;
        this.f225125g = o2.f1.a(x1.j.a(a2.d0.b(pVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 65535, null), new e3(this)), new b3(this));
        this.f225126h = u2.s.b(pVar, false, new d3(state.f225028a.f225143a, this));
        this.f225127i = pVar;
    }

    public static final boolean b(j3 j3Var, long j16, long j17) {
        w2.k1 k1Var = j3Var.f225122d.f225032e;
        if (k1Var != null) {
            int length = k1Var.f388562a.f388551a.f388478d.length();
            int iL = k1Var.l(j16);
            int iL2 = k1Var.l(j17);
            int i16 = length - 1;
            if (iL >= i16 && iL2 >= i16) {
                return true;
            }
            if (iL < 0 && iL2 < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // j1.d4
    public void a() {
    }

    @Override // j1.d4
    public void c() {
        this.f225122d.getClass();
    }

    @Override // j1.d4
    public void d() {
        this.f225122d.getClass();
    }

    public final void e(g1.i0 i0Var) {
        v1.t tVarA = v1.p.f377778d;
        if (i0Var != null) {
            h3 h3Var = new h3(this, i0Var);
            this.f225123e = h3Var;
            tVarA = l2.x0.a(tVarA, h3Var, new i3(this, null));
        }
        this.f225127i = tVarA;
    }
}
