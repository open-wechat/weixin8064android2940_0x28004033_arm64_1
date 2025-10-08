package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import wq4.u45;

/* loaded from: classes10.dex */
public class z1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f167735a;

    public z1(c2 c2Var, e65.b bVar) {
        this.f167735a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "on qry purchase result finish, cgiBack: %s, errType: %s, errCode: %s", fVar, Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167735a;
        if (i16 == 0 && fVar.f66521b == 0) {
            u45 u45Var = (u45) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchInteractor", "on qry purchase result finsih, retcode: %s, retmsg: %s, purchase_state: %s", Integer.valueOf(u45Var.f411319d), u45Var.f411320e, Integer.valueOf(u45Var.f411321f));
            if (u45Var.f411328p != null) {
                WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = new WCPayLqtSaveFetchUIShowDialogEvent();
                wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212269a = ((u45) fVar.f66523d).f411328p;
                wCPayLqtSaveFetchUIShowDialogEvent.e();
            }
            if (u45Var.f411319d == 0) {
                b3.c(u45Var.f411329q);
                bVar.c(u45Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 6L, 1L, false);
            } else {
                bVar.a(u45Var.f411328p != null ? null : u45Var.f411320e);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 7L, 1L, false);
            }
        } else {
            bVar.a(Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 8L, 1L, false);
        }
        return null;
    }
}
