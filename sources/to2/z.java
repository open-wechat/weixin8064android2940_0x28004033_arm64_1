package to2;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ru0.c f366422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f366423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ru0.c cVar, c0 c0Var) {
        super(0);
        this.f366422d = cVar;
        this.f366423e = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p pVarD = ru0.p.d();
        ru0.c cVar = this.f366422d;
        if (cVar == null) {
            cVar = this.f366423e.f366178g;
        }
        pVarD.i(cVar, true);
        com.tencent.mm.plugin.report.service.c1.e(5, 10);
        return oh5.f0.f319900a;
    }
}
