package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.t10;
import wq4.u10;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.wallet_core.model.h1 {
    public f(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t10();
        lVar.f66575b = new u10();
        lVar.f66577d = 1386;
        lVar.f66576c = "/cgi-bin/mmpay-bin/closefundaccount";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        t10 t10Var = (t10) oVarA.f66620a.f66594a;
        t10Var.f410386d = str;
        t10Var.f410387e = i16;
        t10Var.f410388f = b3.f167597a;
        k(oVarA);
    }
}
