package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.nh5;
import wq4.rk6;
import wq4.sk6;

/* loaded from: classes9.dex */
public class c1 extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f200516d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f200517e;

    /* renamed from: f */
    public final String f200518f;

    /* renamed from: g */
    public int f200519g = 0;

    /* renamed from: h */
    public String f200520h;

    /* renamed from: i */
    public int f200521i;

    public c1(String str, int i16, int i17, int i18, String str2, String str3, String str4, String str5, String str6) {
        this.f200518f = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rk6();
        lVar.f66575b = new sk6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifypurchase";
        lVar.f66577d = 414;
        lVar.f66578e = 215;
        lVar.f66579f = 1000000215;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200516d = oVarA;
        rk6 rk6Var = (rk6) oVarA.f66620a.f66594a;
        this.f200518f = str;
        rk6Var.f409136e = str;
        rk6Var.f409137f = i16;
        rk6Var.f409144p = i18;
        rk6Var.f409138g = i17;
        if (!x8.K0(str6)) {
            rk6Var.f409139h = str6;
            rk6Var.f409140i = str5;
        }
        rk6Var.f409141m = str2;
        rk6Var.f409143o = str4;
        if (str3 != null) {
            byte[] bytes = str3.getBytes();
            nh5 nh5Var = new nh5();
            nh5Var.d(bytes);
            rk6Var.f409135d = nh5Var;
        } else {
            rk6Var.f409135d = new nh5();
        }
        rk6Var.f409142n = (int) x8.i1();
        m2.j("MicroMsg.NetSceneVerifyPurchase", "productId:" + str + ",verifyType:" + i16 + ",payType:" + i17 + ",count:%s" + i18 + ",payload:" + str2 + ",purchaseData:" + str3 + ",dataSignature:" + str4 + ",currencyType:" + str5 + ",price:" + str6, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f200517e = u0Var;
        return dispatch(sVar, this.f200516d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 414;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.e("MicroMsg.NetSceneVerifyPurchase", "ErrType:" + i17 + "   errCode:" + i18, null);
        this.f200521i = 0;
        if (i17 != 0 || i18 != 0) {
            this.f200521i = -1;
            this.f200517e.onSceneEnd(i17, i18, str, this);
            return;
        }
        sk6 sk6Var = (sk6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (sk6Var.BaseResponse != null) {
            this.f200519g = sk6Var.f409972f;
            this.f200520h = sk6Var.f409970d;
        }
        this.f200517e.onSceneEnd(i17, i18, str, this);
    }

    public c1(String str, int i16, String str2, String str3, int i17, String str4) {
        this.f200518f = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rk6();
        lVar.f66575b = new sk6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifypurchase";
        lVar.f66577d = 414;
        lVar.f66578e = 215;
        lVar.f66579f = 1000000215;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200516d = oVarA;
        rk6 rk6Var = (rk6) oVarA.f66620a.f66594a;
        this.f200518f = str;
        rk6Var.f409136e = str;
        rk6Var.f409138g = i16;
        if (!x8.K0(str3)) {
            rk6Var.f409139h = str3;
        }
        rk6Var.f409141m = str2;
        rk6Var.f409137f = i17;
        if (str4 != null) {
            byte[] bytes = str4.getBytes();
            nh5 nh5Var = new nh5();
            nh5Var.d(bytes);
            rk6Var.f409135d = nh5Var;
        } else {
            rk6Var.f409135d = new nh5();
        }
        rk6Var.f409142n = (int) x8.i1();
        m2.j("MicroMsg.NetSceneVerifyPurchase", "ProductID:%s, Price:%s, PayType:%s, BillNo:%s", str, str3, Integer.valueOf(i16), str2);
    }
}
