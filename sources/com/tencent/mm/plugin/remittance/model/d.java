package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ev;
import wq4.fv;

/* loaded from: classes4.dex */
public class d extends com.tencent.mm.wallet_core.model.h1 {
    public d(String str, String str2, String str3) {
        ev evVar = new ev();
        evVar.f398524d = str;
        evVar.f398525e = str2;
        evVar.f398526f = str3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = evVar;
        lVar.f66575b = new fv();
        lVar.f66577d = 4969;
        lVar.f66576c = "/cgi-bin/mmpay-bin/recalltransfer";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiTransferRecall", "recall: %s, %s, %s", str, str2, str3);
    }
}
