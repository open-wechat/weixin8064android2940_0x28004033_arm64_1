package f1;

/* loaded from: classes12.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3.l f225069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3.r0 f225070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225071f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f225072g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f225073h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c5 f225074i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c3.v f225075m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225076n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f225077o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(c3.l lVar, c3.r0 r0Var, c3.e0 e0Var, boolean z16, boolean z17, boolean z18, c5 c5Var, c3.v vVar, g1.y0 y0Var, y1.d0 d0Var) {
        super(1);
        this.f225069d = lVar;
        this.f225070e = r0Var;
        this.f225071f = e0Var;
        this.f225072g = z16;
        this.f225073h = z18;
        this.f225074i = c5Var;
        this.f225075m = vVar;
        this.f225076n = y0Var;
        this.f225077o = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        int i16 = this.f225069d.f19310e;
        ki5.v[] vVarArr = u2.l0.f369072a;
        u2.l0.f369081j.a(semantics, vVarArr[11], new c3.k(i16));
        w2.d dVar = this.f225070e.f19333a;
        kotlin.jvm.internal.o.g(dVar, "<set-?>");
        u2.l0.f369079h.a(semantics, vVarArr[9], dVar);
        c3.e0 e0Var = this.f225071f;
        long j16 = e0Var.f19283b;
        u2.l0.f369080i.a(semantics, vVarArr[10], new w2.m1(j16));
        boolean z16 = this.f225072g;
        if (!z16) {
            u2.l0.a(semantics);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        c5 c5Var = this.f225074i;
        a1 a1Var = new a1(c5Var);
        u2.n0 n0Var = u2.j.f369051a;
        u2.a aVar = new u2.a(null, a1Var);
        u2.k kVar = (u2.k) semantics;
        kVar.g(n0Var, aVar);
        kVar.g(u2.j.f369058h, new u2.a(null, new b1(c5Var)));
        kVar.g(u2.j.f369057g, new u2.a(null, new c1(this.f225075m, this.f225072g, this.f225071f, this.f225076n, this.f225074i)));
        y1.d0 d0Var = this.f225077o;
        boolean z17 = this.f225073h;
        u2.l0.b(semantics, null, new d1(c5Var, d0Var, z17));
        g1.y0 y0Var = this.f225076n;
        kVar.g(u2.j.f369053c, new u2.a(null, new e1(y0Var)));
        if (!w2.m1.b(e0Var.f19283b)) {
            kVar.g(u2.j.f369059i, new u2.a(null, new f1(y0Var)));
            if (z16 && !z17) {
                kVar.g(u2.j.f369060j, new u2.a(null, new g1(y0Var)));
            }
        }
        if (z16 && !z17) {
            kVar.g(u2.j.f369061k, new u2.a(null, new h1(y0Var)));
        }
        return f0Var;
    }
}
