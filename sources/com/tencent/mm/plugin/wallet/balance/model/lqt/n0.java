package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtDetailUIShowDialogEvent;
import wq4.u10;

/* loaded from: classes4.dex */
public class n0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f167668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f167669b;

    public n0(s0 s0Var, e65.b bVar) {
        this.f167669b = s0Var;
        this.f167668a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "on close lqt account finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        this.f167669b.getClass();
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_LQT_OPEN_FLAG_INT_SYNC, -1);
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_LQT_ENTRY_WORDING_STRING_SYNC, null);
        int i16 = fVar.f66520a;
        e65.b bVar = this.f167668a;
        if (i16 == 0 && fVar.f66521b == 0) {
            u10 u10Var = (u10) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "on close lqt account finsih, retcode: %s, retmsg: %s", Integer.valueOf(u10Var.f411218d), u10Var.f411219e);
            if (u10Var.f411220f != null) {
                WCPayLqtDetailUIShowDialogEvent wCPayLqtDetailUIShowDialogEvent = new WCPayLqtDetailUIShowDialogEvent();
                wCPayLqtDetailUIShowDialogEvent.f52288g.f214691a = u10Var.f411220f;
                wCPayLqtDetailUIShowDialogEvent.e();
            }
            if (u10Var.f411218d == 0) {
                b3.c(u10Var.f411221g);
                bVar.c(u10Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 15L, 1L, false);
            } else {
                bVar.a(u10Var.f411220f != null ? null : u10Var.f411219e);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 16L, 1L, false);
            }
        } else {
            bVar.a(Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 17L, 1L, false);
        }
        return null;
    }
}
