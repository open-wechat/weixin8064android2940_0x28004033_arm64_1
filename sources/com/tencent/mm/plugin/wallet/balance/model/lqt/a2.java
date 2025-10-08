package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import wq4.ya5;

/* loaded from: classes10.dex */
public class a2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f167589a;

    public a2(c2 c2Var, e65.b bVar) {
        this.f167589a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "on redeem fund finish, cgiBack: %s, errType: %s, errCode: %s", fVar, Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167589a;
        if (i16 == 0 && fVar.f66521b == 0) {
            ya5 ya5Var = (ya5) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "on redeem fund finsih, retcode: %s, retmsg: %s", Integer.valueOf(ya5Var.f415054d), ya5Var.f415055e);
            if (ya5Var.f415066s != null) {
                WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = new WCPayLqtSaveFetchUIShowDialogEvent();
                wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212269a = ((ya5) fVar.f66523d).f415066s;
                wCPayLqtSaveFetchUIShowDialogEvent.e();
            }
            if (ya5Var.f415054d == 0) {
                b3.c(ya5Var.f415067t);
                bVar.c(ya5Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 12L, 1L, false);
            } else {
                if (ya5Var.f415066s != null) {
                    ya5Var = null;
                }
                bVar.a(ya5Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 13L, 1L, false);
            }
        } else {
            bVar.a(Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 14L, 1L, false);
        }
        return null;
    }
}
