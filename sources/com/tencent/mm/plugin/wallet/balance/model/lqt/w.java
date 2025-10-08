package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.iz4;
import wq4.jz4;
import wq4.mc;

/* loaded from: classes10.dex */
public class w extends com.tencent.mm.wallet_core.model.h1 {
    public w(int i16, mc mcVar, int i17, int i18, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new iz4();
        lVar.f66575b = new jz4();
        lVar.f66577d = 1324;
        lVar.f66576c = "/cgi-bin/mmpay-bin/preredeemfund";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        iz4 iz4Var = (iz4) oVarA.f66620a.f66594a;
        iz4Var.f401983d = i16;
        if (mcVar != null) {
            iz4Var.f401984e = 1;
            iz4Var.f401985f = mcVar;
        } else {
            iz4Var.f401984e = 0;
            iz4Var.f401985f = null;
        }
        iz4Var.f401986g = i17;
        iz4Var.f401987h = i18;
        iz4Var.f401988i = str;
        iz4Var.f401989m = b3.f167597a;
        k(oVarA);
    }
}
