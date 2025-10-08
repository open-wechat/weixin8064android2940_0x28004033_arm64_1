package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import wq4.wz4;
import wq4.xz4;

/* loaded from: classes8.dex */
public class b1 extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f200506d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f200507e;

    /* renamed from: f */
    public final String f200508f;

    /* renamed from: g */
    public final String f200509g;

    /* renamed from: h */
    public final String f200510h;

    public b1(String str, String str2, String str3, int i16, int i17, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wz4();
        lVar.f66575b = new xz4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/preparepurchase";
        lVar.f66577d = v2helper.EMethodOutputVolumeGainEnable;
        lVar.f66578e = com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
        lVar.f66579f = 1000000214;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200506d = oVarA;
        wz4 wz4Var = (wz4) oVarA.f66620a.f66594a;
        this.f200508f = str;
        wz4Var.f413859d = str;
        this.f200510h = str2;
        wz4Var.f413860e = str2;
        this.f200509g = str3;
        wz4Var.f413861f = str3;
        wz4Var.f413862g = i17;
        wz4Var.f413864i = i16;
        wz4Var.f413863h = str4;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f200507e = u0Var;
        return dispatch(sVar, this.f200506d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodOutputVolumeGainEnable;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.e("MicroMsg.NetScenePreparePurchase", "ErrType:" + i17 + ",errCode:" + i18 + ",errMsg:" + str, null);
        if (i17 == 0 && i18 == 0) {
            this.f200507e.onSceneEnd(i17, i18, str, this);
        } else {
            this.f200507e.onSceneEnd(i17, i18, str, this);
        }
    }

    public b1(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wz4();
        lVar.f66575b = new xz4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/preparepurchase";
        lVar.f66577d = v2helper.EMethodOutputVolumeGainEnable;
        lVar.f66578e = com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
        lVar.f66579f = 1000000214;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200506d = oVarA;
        wz4 wz4Var = (wz4) oVarA.f66620a.f66594a;
        this.f200508f = str;
        wz4Var.f413859d = str;
        this.f200510h = str2;
        wz4Var.f413860e = str2;
        wz4Var.f413862g = i16;
    }
}
