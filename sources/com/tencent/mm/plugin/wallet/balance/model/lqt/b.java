package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.v10;
import wq4.w10;

/* loaded from: classes4.dex */
public class b extends com.tencent.mm.wallet_core.model.h1 {
    public b(String str) {
        v10 v10Var = new v10();
        v10Var.f412151e = str;
        v10Var.f412150d = (int) System.currentTimeMillis();
        v10Var.f412152f = b3.f167597a;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = v10Var;
        lVar.f66575b = new w10();
        lVar.f66577d = 2512;
        lVar.f66576c = "/cgi-bin/mmpay-bin/lqtlqautoin/closeautolqtolqt";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
