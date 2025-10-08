package com.tencent.mm.plugin.webview.model;

import wq4.s34;
import wq4.x34;
import wq4.y34;

/* loaded from: classes2.dex */
public class p1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f172986d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f172987e;

    /* renamed from: f */
    public final String f172988f;

    /* renamed from: g */
    public final String f172989g;

    public p1(String str, String str2, s34 s34Var) {
        this.f172988f = str;
        this.f172989g = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x34();
        lVar.f66575b = new y34();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/mmbizjsapi_uploadcdninfo";
        lVar.f66577d = 1034;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172986d = oVarA;
        x34 x34Var = (x34) oVarA.f66620a.f66594a;
        x34Var.f413974d = str;
        x34Var.f413975e = s34Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172987e = u0Var;
        return dispatch(sVar, this.f172986d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1034;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadCdnInfo", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f172987e.onSceneEnd(i17, i18, str, this);
    }
}
