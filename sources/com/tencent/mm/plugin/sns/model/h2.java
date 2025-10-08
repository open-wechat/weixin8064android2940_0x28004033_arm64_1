package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.wl4;
import wq4.xl4;

/* loaded from: classes.dex */
public class h2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154430d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154431e;

    /* renamed from: f, reason: collision with root package name */
    public final int f154432f;

    public h2(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wl4();
        lVar.f66575b = new xl4();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_checkgrant";
        lVar.f66577d = 2842;
        this.f154432f = i16;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154430d = oVarA;
        wl4 wl4Var = (wl4) oVarA.f66620a.f66594a;
        rg0.j1.i();
        int iH = rg0.j1.b().h();
        wl4Var.f413529d = iH;
        wl4Var.f413530e = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOauthCheckGrant", "init useruin:%d, bizuin:%d", Integer.valueOf(iH), Integer.valueOf(wl4Var.f413530e));
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneOauthCheckGrant");
        this.f154431e = u0Var;
        int iDispatch = dispatch(sVar, this.f154430d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneOauthCheckGrant");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneOauthCheckGrant");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneOauthCheckGrant");
        return 2842;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneOauthCheckGrant");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOauthCheckGrant", "onGYNetEnd netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        if (i17 == 0 && i18 == 0) {
            xl4 xl4Var = (xl4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            int i19 = this.f154432f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOauthCheckGrant", "onGYNetEnd bizUin:%d, status:%d", Integer.valueOf(i19), Integer.valueOf(xl4Var.f414457d));
            if (i19 == -1216949095) {
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_OPEN_UPLOAD_WEISHI_BOOLEAN_SYNC, Boolean.valueOf(xl4Var.f414457d == 1));
            }
        }
        this.f154431e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneOauthCheckGrant");
    }
}
