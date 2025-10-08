package com.tencent.mm.plugin.webview.model;

/* loaded from: classes4.dex */
public class t0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f173043d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f173044e;

    public t0(String str, String str2, byte[] bArr, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.m3();
        lVar.f66575b = new wq4.n3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_addavatar";
        lVar.f66577d = 2500;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f173043d = oVarA;
        wq4.m3 m3Var = (wq4.m3) oVarA.f66620a.f66594a;
        m3Var.f404624h = str;
        m3Var.f404620d = str2;
        m3Var.f404621e = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        m3Var.f404623g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f173044e = u0Var;
        return dispatch(sVar, this.f173043d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2500;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f173044e.onSceneEnd(i17, i18, str, this);
    }

    public t0(String str, String str2, String str3, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.m3();
        lVar.f66575b = new wq4.n3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_addavatar";
        lVar.f66577d = 2500;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f173043d = oVarA;
        wq4.m3 m3Var = (wq4.m3) oVarA.f66620a.f66594a;
        m3Var.f404624h = str;
        m3Var.f404620d = str2;
        m3Var.f404622f = str3;
        m3Var.f404623g = i16;
    }
}
