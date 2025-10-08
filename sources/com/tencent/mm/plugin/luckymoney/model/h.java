package com.tencent.mm.plugin.luckymoney.model;

import wq4.ke3;
import wq4.le3;

/* loaded from: classes2.dex */
public class h extends com.tencent.mm.wallet_core.model.h1 {
    public h(String str, int i16) {
        ke3 ke3Var = new ke3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ke3Var;
        lVar.f66575b = new le3();
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_hongbao_envelope_transfer_new_cgi, 1) == 1;
        if (z16) {
            lVar.f66577d = 3857;
            lVar.f66576c = "/cgi-bin/micromsg-bin/getshowsourcenew";
            lVar.f66588o = 1;
        } else {
            lVar.f66577d = 2620;
            lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/getshowsource";
            lVar.f66588o = 2;
        }
        ke3Var.f403072d = str;
        ke3Var.f403073e = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiGetShowSource", "request\uff0cisNew: %s\uff0ctype\uff1a%s, lastPageData\uff1a%s", Boolean.valueOf(z16), Integer.valueOf(i16), str);
        k(lVar.a());
    }
}
