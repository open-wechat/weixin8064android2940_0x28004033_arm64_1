package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.vy5;
import wq4.wy5;

/* loaded from: classes4.dex */
public class o3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f154797d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f154798e;

    public o3(String str, com.tencent.mm.plugin.sns.storage.y1 y1Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vy5();
        lVar.f66575b = new wy5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnswwlikecover";
        lVar.f66577d = 4051;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154797d = oVarA;
        vy5 vy5Var = (vy5) oVarA.f66620a.f66594a;
        vy5Var.f412965d = str;
        String str2 = y1Var.field_bgUrl;
        vy5Var.f412966e = str2;
        String str3 = y1Var.field_imBGmd5sum;
        vy5Var.f412967f = str3;
        String str4 = y1Var.field_imBGfileid;
        vy5Var.f412968g = str4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwLikeCover", "SnsWwLikeCover username:%s, bgUrl:%s, bgMd5:%s, fileId:%s", str, str2, str3, str4);
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwLikeCover");
        this.f154798e = u0Var;
        int iDispatch = dispatch(sVar, this.f154797d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwLikeCover");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwLikeCover");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwLikeCover");
        return 4051;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwLikeCover");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsWwLikeCover", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        this.f154798e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsWwLikeCover");
    }
}
