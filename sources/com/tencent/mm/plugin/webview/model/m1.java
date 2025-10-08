package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.opensdk.modelmsg.SendAuth;
import wq4.ij5;
import wq4.jj5;
import wq4.zp4;

/* loaded from: classes6.dex */
public class m1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172946d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172947e;

    public m1(String str, SendAuth.Req req, String str2, String str3, String str4, int i16, zp4 zp4Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ij5();
        lVar.f66575b = new jj5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/sdk_oauth_authorize";
        lVar.f66577d = 1388;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172946d = oVarA;
        ij5 ij5Var = (ij5) oVarA.f66620a.f66594a;
        ij5Var.f401640d = str;
        ij5Var.f401641e = req.scope;
        ij5Var.f401642f = req.state;
        ij5Var.f401646m = req.extData;
        ij5Var.f401644h = str2;
        ij5Var.f401645i = str3;
        ij5Var.f401650q = req.isOption1;
        ij5Var.f401652s = req.nonAutomatic;
        if (str4 != null) {
            ij5Var.f401648o = str4;
        }
        ij5Var.f401649p = i16;
        try {
            ij5Var.f401651r = new com.tencent.mm.protobuf.g(zp4Var.toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSDKOauthAuthorize", "toByteArray ex %s", e16.getMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSDKOauthAuthorize", "NetSceneSDKOauthAuthorize isOption1=%b, token=%s, authenticationResult= %d, nonAutomatic=%b", Boolean.valueOf(req.isOption1), ij5Var.f401648o, Integer.valueOf(i16), Boolean.valueOf(ij5Var.f401652s));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172947e = u0Var;
        return dispatch(sVar, this.f172946d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1388;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f172947e.onSceneEnd(i17, i18, str, this);
    }
}
