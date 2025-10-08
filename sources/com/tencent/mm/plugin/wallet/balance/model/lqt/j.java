package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.um4;
import wq4.vm4;

/* loaded from: classes4.dex */
public class j extends com.tencent.mm.wallet_core.model.h1 {
    public j(int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new um4();
        lVar.f66575b = new vm4();
        lVar.f66577d = 2585;
        lVar.f66576c = "/cgi-bin/mmpay-bin/onclickpurchase";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        um4 um4Var = (um4) oVarA.f66620a.f66594a;
        um4Var.f411774d = i16;
        um4Var.f411775e = i17;
        um4Var.f411779i = b3.f167597a;
        k(oVarA);
    }

    public j(int i16, int i17, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new um4();
        lVar.f66575b = new vm4();
        lVar.f66577d = 2585;
        lVar.f66576c = "/cgi-bin/mmpay-bin/onclickpurchase";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        um4 um4Var = (um4) oVarA.f66620a.f66594a;
        um4Var.f411774d = i16;
        um4Var.f411775e = i17;
        um4Var.f411779i = b3.f167597a;
        if (j16 > 0) {
            um4Var.f411778h = j16;
        }
        k(oVarA);
    }
}
