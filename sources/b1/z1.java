package b1;

/* loaded from: classes12.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f10870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f10871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2.i f10872f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f10873g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f10874h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2.b f10875i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(di5.l lVar, boolean z16, u2.i iVar, di5.p pVar, di5.l lVar2, u2.b bVar) {
        super(1);
        this.f10870d = lVar;
        this.f10871e = z16;
        this.f10872f = iVar;
        this.f10873g = pVar;
        this.f10874h = lVar2;
        this.f10875i = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        ki5.v[] vVarArr = u2.l0.f369072a;
        di5.l mapping = this.f10870d;
        kotlin.jvm.internal.o.g(mapping, "mapping");
        u2.k kVar = (u2.k) semantics;
        kVar.g(u2.h0.f369046z, mapping);
        boolean z16 = this.f10871e;
        u2.i iVar = this.f10872f;
        if (z16) {
            u2.l0.g(semantics, iVar);
        } else {
            u2.l0.e(semantics, iVar);
        }
        di5.p pVar = this.f10873g;
        if (pVar != null) {
            u2.l0.c(semantics, null, pVar, 1, null);
        }
        di5.l lVar = this.f10874h;
        if (lVar != null) {
            kVar.g(u2.j.f369055e, new u2.a(null, lVar));
        }
        u2.b bVar = this.f10875i;
        kotlin.jvm.internal.o.g(bVar, "<set-?>");
        u2.l0.f369082k.a(semantics, u2.l0.f369072a[13], bVar);
        return oh5.f0.f319900a;
    }
}
