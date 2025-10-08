package y62;

/* loaded from: classes3.dex */
public final class kg implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sg f431110a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f431111b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f431112c;

    public kg(sg sgVar, String str, String str2) {
        this.f431110a = sgVar;
        this.f431111b = str;
        this.f431112c = str2;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e(this.f431110a.f431695m, "invokeLiteApp createStore fail!", null);
    }

    @Override // i40.f0
    public void success() {
        sg sgVar = this.f431110a;
        com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "invokeLiteApp createStore success!", null);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        ((com.tencent.mm.feature.lite.i) g0Var).lb(sgVar.V3(), this.f431111b, this.f431112c);
    }
}
