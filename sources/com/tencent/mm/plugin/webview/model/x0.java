package com.tencent.mm.plugin.webview.model;

import wq4.t34;
import wq4.u34;

/* loaded from: classes2.dex */
public class x0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f173121d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f173122e;

    /* renamed from: f */
    public final String f173123f;

    /* renamed from: g */
    public final String f173124g;

    public x0(String str, String str2) {
        this.f173123f = str;
        this.f173124g = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t34();
        lVar.f66575b = new u34();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/mmbizjsapi_downloadcdninfo";
        lVar.f66577d = 1035;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f173121d = oVarA;
        t34 t34Var = (t34) oVarA.f66620a.f66594a;
        t34Var.f410439d = str;
        t34Var.f410440e = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadCdnInfo", "download cdn info, appid : %s, mediaId : %s", str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f173122e = u0Var;
        return dispatch(sVar, this.f173121d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1035;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadCdnInfo", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f173122e.onSceneEnd(i17, i18, str, this);
    }
}
