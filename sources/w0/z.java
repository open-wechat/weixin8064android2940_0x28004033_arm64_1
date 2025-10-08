package w0;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2.h f388095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f388096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f388097f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f388098g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f388099h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f388100i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(u2.h hVar, String str, di5.a aVar, String str2, boolean z16, di5.a aVar2) {
        super(1);
        this.f388095d = hVar;
        this.f388096e = str;
        this.f388097f = aVar;
        this.f388098g = str2;
        this.f388099h = z16;
        this.f388100i = aVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        u2.h hVar = this.f388095d;
        if (hVar != null) {
            u2.l0.f(semantics, hVar.f369020a);
        }
        u2.l0.b(semantics, this.f388096e, new x(this.f388100i));
        di5.a aVar = this.f388097f;
        if (aVar != null) {
            y yVar = new y(aVar);
            ((u2.k) semantics).g(u2.j.f369053c, new u2.a(this.f388098g, yVar));
        }
        if (!this.f388099h) {
            u2.l0.a(semantics);
        }
        return oh5.f0.f319900a;
    }
}
