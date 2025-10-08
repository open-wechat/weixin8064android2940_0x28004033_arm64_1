package com.tencent.mm.plugin.luckymoney.model;

import wq4.bd3;
import wq4.cd3;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.wallet_core.model.h1 {
    public i(int i16, String str, String str2) {
        bd3 bd3Var = new bd3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = bd3Var;
        lVar.f66575b = new cd3();
        lVar.f66577d = 3858;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getredpacketpreview";
        lVar.f66588o = 1;
        bd3Var.f395462e = i16;
        bd3Var.f395463f = str2;
        bd3Var.f395461d = str;
        k(lVar.a());
    }
}
