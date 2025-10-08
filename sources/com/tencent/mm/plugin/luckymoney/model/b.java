package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.wxmm.v2helper;
import wq4.a50;
import wq4.b50;

/* loaded from: classes2.dex */
public class b extends com.tencent.mm.wallet_core.model.h1 {
    public b(String str) {
        a50 a50Var = new a50();
        a50Var.f394443d = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = a50Var;
        lVar.f66575b = new b50();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_hongbao_envelope_transfer_new_cgi, 1) == 1) {
            lVar.f66577d = v2helper.EMethodSetCarplayOff;
            lVar.f66576c = "/cgi-bin/micromsg-bin/confirmshowsourcenew";
            lVar.f66588o = 1;
        } else {
            lVar.f66577d = 2968;
            lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/confirmshowsource";
            lVar.f66588o = 2;
        }
        k(lVar.a());
    }
}
