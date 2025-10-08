package com.tencent.mm.plugin.webview.model;

import wq4.or3;
import wq4.pr3;

/* loaded from: classes.dex */
public class c1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172763d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172764e;

    public c1(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new or3();
        lVar.f66575b = new pr3();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibggetuseropenid";
        lVar.f66577d = 1566;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172764e = oVarA;
        or3 or3Var = (or3) oVarA.f66620a.f66594a;
        or3Var.f406749d = str2;
        or3Var.f406750e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetUserOpenId", "doScene", null);
        this.f172763d = u0Var;
        return dispatch(sVar, this.f172764e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1566;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetUserOpenId", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172763d.onSceneEnd(i17, i18, str, this);
    }
}
