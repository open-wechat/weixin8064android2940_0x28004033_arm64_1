package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import wq4.g35;

/* loaded from: classes10.dex */
public class y1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f167726a;

    public y1(c2 c2Var, e65.b bVar) {
        this.f167726a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "on purchaseFund finish, cgiBack: %s, errType: %s, errCode: %s", fVar, Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167726a;
        if (i16 == 0 && fVar.f66521b == 0) {
            g35 g35Var = (g35) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "on purchaseFund finsih, retcode: %s, retmsg: %s, prepayid: %s, out_trade_no: %s", Integer.valueOf(g35Var.f399592d), g35Var.f399593e, g35Var.f399594f, g35Var.f399595g);
            if (g35Var.f399599n != null) {
                WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = new WCPayLqtSaveFetchUIShowDialogEvent();
                wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212269a = ((g35) fVar.f66523d).f399599n;
                wCPayLqtSaveFetchUIShowDialogEvent.e();
            }
            if (g35Var.f399592d == 0) {
                b3.c(g35Var.f399600o);
                bVar.c(fVar.f66523d);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 3L, 1L, false);
            } else {
                bVar.a(g35Var.f399599n != null ? null : g35Var.f399593e);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(664L, 4L, 1L, false);
            }
        } else {
            bVar.a(Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(664L, 5L, 1L, false);
        }
        return null;
    }
}
