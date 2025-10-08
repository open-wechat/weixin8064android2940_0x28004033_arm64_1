package qb2;

/* loaded from: classes3.dex */
public final class d5 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dd f334259b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n5 f334260c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.s f334261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334262e;

    public d5(tb2.e eVar, dd ddVar, n5 n5Var, di5.s sVar, int i16) {
        this.f334258a = eVar;
        this.f334259b = ddVar;
        this.f334260c = n5Var;
        this.f334261d = sVar;
        this.f334262e = i16;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "share live success!", null);
        ah0.v.V(new c5(this.f334258a, this.f334259b, this.f334260c, this.f334261d, this.f334262e));
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "share live fail!", null);
        ah0.v.V(new b5(this.f334259b, this.f334261d, i17, i16, str));
    }
}
