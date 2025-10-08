package com.tencent.mm.plugin.webview.model;

/* loaded from: classes2.dex */
public class w0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f173090d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f173091e;

    /* renamed from: f */
    public final String f173092f;

    public w0(String str, String str2, String str3) {
        this.f173092f = str3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.k3();
        lVar.f66575b = new wq4.l3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_addavatarheadimg";
        lVar.f66577d = 2667;
        lVar.f66578e = 2667;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f173090d = oVarA;
        wq4.k3 k3Var = (wq4.k3) oVarA.f66620a.f66594a;
        k3Var.f402842d = str;
        k3Var.f402843e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f173091e = u0Var;
        return dispatch(sVar, this.f173090d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2667;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCreateAvatar", "NetSceneCreateAvatar:  netId = %d, errType = %d,errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f173091e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
