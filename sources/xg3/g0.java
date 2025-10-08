package xg3;

/* loaded from: classes2.dex */
public class g0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f423444d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f423445e;

    public g0() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3889;
        lVar.f66574a = new t0();
        lVar.f66575b = new u0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/unbindxmail";
        this.f423444d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f423445e = u0Var;
        return dispatch(sVar, this.f423444d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3889;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f423445e.onSceneEnd(i17, i18, str, this);
    }
}
