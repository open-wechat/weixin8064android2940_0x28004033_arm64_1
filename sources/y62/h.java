package y62;

/* loaded from: classes3.dex */
public final class h implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f430783a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f430784b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f430785c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f430786d;

    public h(k kVar, String str, String str2, String str3) {
        this.f430783a = kVar;
        this.f430784b = str;
        this.f430785c = str2;
        this.f430786d = str3;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e(this.f430783a.f431055m, "invokeLiteApp createStore fail!", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430783a.f431055m, "invokeLiteApp createStore success!", null);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        ((com.tencent.mm.feature.lite.i) g0Var).lb(this.f430784b, this.f430785c, this.f430786d);
    }
}
