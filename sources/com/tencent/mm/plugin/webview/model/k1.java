package com.tencent.mm.plugin.webview.model;

import wq4.c45;
import wq4.d45;
import wq4.zp4;

/* loaded from: classes2.dex */
public class k1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172930d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172931e;

    public k1(String str, zp4 zp4Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c45();
        lVar.f66575b = new d45();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/qrconnect_authorize";
        lVar.f66577d = 2543;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172930d = oVarA;
        c45 c45Var = (c45) oVarA.f66620a.f66594a;
        c45Var.f396152d = str;
        try {
            c45Var.f396153e = new com.tencent.mm.protobuf.g(zp4Var.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQRCodeOauthAuthorize", "toByteArray ex %s", e16.getMessage());
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172931e = u0Var;
        return dispatch(sVar, this.f172930d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2543;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f172931e.onSceneEnd(i17, i18, str, this);
    }
}
