package com.tencent.mm.plugin.game.model;

/* loaded from: classes4.dex */
public class c3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f131822d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f131823e;

    public c3(String str, String str2, boolean z16, boolean z17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.v1();
        lVar.f66575b = new vv2.w1();
        lVar.f66576c = "/cgi-bin/mmgame-bin/newgetgamedetail";
        lVar.f66577d = 1217;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131823e = oVarA;
        vv2.v1 v1Var = (vv2.v1) oVarA.f66620a.f66594a;
        v1Var.f386831d = str;
        v1Var.f386832e = str2;
        v1Var.f386833f = z16;
        v1Var.f386836i = z17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131822d = u0Var;
        return dispatch(sVar, this.f131823e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1217;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameDetailNew", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131822d.onSceneEnd(i17, i18, str, this);
    }
}
