package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.vp4;
import wq4.wp4;

/* loaded from: classes4.dex */
public class d extends com.tencent.mm.wallet_core.model.h1 {
    public d(String str) {
        vp4 vp4Var = new vp4();
        vp4Var.f412725d = (int) System.currentTimeMillis();
        vp4Var.f412726e = str;
        vp4Var.f412727f = b3.f167597a;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vp4Var;
        lVar.f66575b = new wp4();
        lVar.f66577d = 2896;
        lVar.f66576c = "/cgi-bin/mmpay-bin/lqtlqautoin/openlqautotrans";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
