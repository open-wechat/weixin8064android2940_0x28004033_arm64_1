package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import wq4.a50;
import wq4.b50;

/* loaded from: classes2.dex */
public class c extends com.tencent.mm.wallet_core.model.h1 {
    public c(String str) {
        a50 a50Var = new a50();
        a50Var.f394443d = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = a50Var;
        lVar.f66575b = new b50();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_hongbao_envelope_transfer_new_cgi, 1) == 1) {
            lVar.f66577d = TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION;
            lVar.f66576c = "/cgi-bin/micromsg-bin/deleteshowsourcenew";
            lVar.f66588o = 1;
        } else {
            lVar.f66577d = 2665;
            lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/deleteshowsource";
            lVar.f66588o = 2;
        }
        k(lVar.a());
    }
}
