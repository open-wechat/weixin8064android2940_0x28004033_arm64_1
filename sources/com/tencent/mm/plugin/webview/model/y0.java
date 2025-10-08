package com.tencent.mm.plugin.webview.model;

import wq4.a13;
import wq4.z03;

/* loaded from: classes.dex */
public class y0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f173139d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f173140e;

    public y0(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new z03();
        lVar.f66575b = new a13();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/getappticket";
        lVar.f66577d = 1097;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f173140e = oVarA;
        z03 z03Var = (z03) oVarA.f66620a.f66594a;
        z03Var.f415671d = str;
        z03Var.f415672e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f173139d = u0Var;
        return dispatch(sVar, this.f173140e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1097;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppTicket", "errType = " + i17 + ", errCode = " + i18, null);
        this.f173139d.onSceneEnd(i17, i18, str, this);
    }
}
