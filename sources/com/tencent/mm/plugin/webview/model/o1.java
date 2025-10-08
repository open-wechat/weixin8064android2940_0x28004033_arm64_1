package com.tencent.mm.plugin.webview.model;

import wq4.bb6;
import wq4.cb6;

/* loaded from: classes.dex */
public class o1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172970d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172971e;

    public o1(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bb6();
        lVar.f66575b = new cb6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/transid";
        lVar.f66577d = q81.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172971e = oVarA;
        bb6 bb6Var = (bb6) oVarA.f66620a.f66594a;
        bb6Var.f395441d = str;
        bb6Var.f395443f = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgToSpecifiedContact", "doScene", null);
        this.f172970d = u0Var;
        return dispatch(sVar, this.f172971e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return q81.c.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgToSpecifiedContact", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172970d.onSceneEnd(i17, i18, str, this);
    }
}
