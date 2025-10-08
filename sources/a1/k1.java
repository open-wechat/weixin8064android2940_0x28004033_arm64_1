package a1;

/* loaded from: classes12.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f251e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2.i f252f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f253g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f254h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2.b f255i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(di5.l lVar, boolean z16, u2.i iVar, di5.p pVar, di5.l lVar2, u2.b bVar) {
        super(1);
        this.f250d = lVar;
        this.f251e = z16;
        this.f252f = iVar;
        this.f253g = pVar;
        this.f254h = lVar2;
        this.f255i = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        ki5.v[] vVarArr = u2.l0.f369072a;
        di5.l mapping = this.f250d;
        kotlin.jvm.internal.o.g(mapping, "mapping");
        u2.k kVar = (u2.k) semantics;
        kVar.g(u2.h0.f369046z, mapping);
        boolean z16 = this.f251e;
        u2.i iVar = this.f252f;
        if (z16) {
            u2.l0.g(semantics, iVar);
        } else {
            u2.l0.e(semantics, iVar);
        }
        di5.p pVar = this.f253g;
        if (pVar != null) {
            u2.l0.c(semantics, null, pVar, 1, null);
        }
        di5.l lVar = this.f254h;
        if (lVar != null) {
            kVar.g(u2.j.f369055e, new u2.a(null, lVar));
        }
        u2.b bVar = this.f255i;
        kotlin.jvm.internal.o.g(bVar, "<set-?>");
        u2.l0.f369082k.a(semantics, u2.l0.f369072a[13], bVar);
        return oh5.f0.f319900a;
    }
}
