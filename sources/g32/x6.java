package g32;

/* loaded from: classes2.dex */
public final class x6 extends qp2.u {

    /* renamed from: g */
    public final String f235800g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235801h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235802i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(String query) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(query, "query");
        this.f235800g = "Finder.NetSceneRingtoneSuggestion";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8968;
        lVar.f66576c = "/cgi-bin/micromsg-bin/ringbacksearchwordsuggest";
        yq4.s0 s0Var = new yq4.s0();
        s0Var.f438810d = query;
        lVar.f66574a = s0Var;
        lVar.f66575b = new yq4.t0();
        this.f235801h = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235800g, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235802i;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235802i = u0Var;
        return dispatch(sVar, this.f235801h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8968;
    }
}
