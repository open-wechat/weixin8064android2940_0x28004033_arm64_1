package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.xa5;
import wq4.ya5;

/* loaded from: classes8.dex */
public class a0 extends com.tencent.mm.wallet_core.model.h1 implements com.tencent.mm.wallet_core.model.t {
    public a0(int i16, String str, String str2, int i17, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xa5();
        lVar.f66575b = new ya5();
        lVar.f66577d = 1338;
        lVar.f66576c = "/cgi-bin/mmpay-bin/redeemfund";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        xa5 xa5Var = (xa5) oVarA.f66620a.f66594a;
        xa5Var.f414167d = i16;
        xa5Var.f414169f = str;
        xa5Var.f414168e = str2;
        xa5Var.f414170g = i17;
        xa5Var.f414171h = str3;
        xa5Var.f414172i = b3.f167597a;
        k(oVarA);
    }
}
