package com.tencent.mm.plugin.game.model;

/* loaded from: classes4.dex */
public class g3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f131885d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f131886e;

    public g3(int i16, int i17, int i18, int i19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetMoreGameList", "offset: %d, limit: %d, type: %d, cat: %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.m2();
        lVar.f66575b = new vv2.n2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/newgetmoregamelist";
        lVar.f66577d = 1220;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131886e = oVarA;
        vv2.m2 m2Var = (vv2.m2) oVarA.f66620a.f66594a;
        m2Var.f386609d = i16;
        m2Var.f386610e = i17;
        m2Var.f386611f = com.tencent.mm.sdk.platformtools.k2.d();
        m2Var.f386612g = i18;
        m2Var.f386613h = i19;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131885d = u0Var;
        return dispatch(sVar, this.f131886e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1220;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetMoreGameList", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131885d.onSceneEnd(i17, i18, str, this);
    }
}
