package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtDetailUIShowDialogEvent;
import wq4.y45;

/* loaded from: classes4.dex */
public class m0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f167665a;

    public m0(s0 s0Var, e65.b bVar) {
        this.f167665a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "on qryusrfunddetail finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167665a;
        if (i16 == 0 && fVar.f66521b == 0) {
            y45 y45Var = (y45) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "on qryusrfunddetail finsih, retcode: %s, retmsg: %s", Integer.valueOf(y45Var.f414897d), y45Var.f414898e);
            if (y45Var.f414913r1 != null) {
                WCPayLqtDetailUIShowDialogEvent wCPayLqtDetailUIShowDialogEvent = new WCPayLqtDetailUIShowDialogEvent();
                wCPayLqtDetailUIShowDialogEvent.f52288g.f214691a = y45Var.f414913r1;
                wCPayLqtDetailUIShowDialogEvent.e();
            }
            if (y45Var.f414897d == 0) {
                b3.c(y45Var.f414915s1);
                ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_NEW_LQT_LONG_SYNC, Long.valueOf(y45Var.f414899f));
                bVar.c(y45Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 0L, 1L, false);
            } else {
                bVar.a(y45Var.f414913r1 != null ? null : y45Var.f414898e);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 1L, 1L, false);
            }
        } else {
            bVar.a(Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 2L, 1L, false);
        }
        return null;
    }
}
