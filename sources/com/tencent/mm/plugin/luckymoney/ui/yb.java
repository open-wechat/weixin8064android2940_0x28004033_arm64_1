package com.tencent.mm.plugin.luckymoney.ui;

import java.util.HashMap;
import wq4.em3;

/* loaded from: classes10.dex */
public final class yb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f139056d;

    public yb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f139056d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String str2;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f139056d;
        if (luckyMoneyNewPrepareUI.isFinishing() || luckyMoneyNewPrepareUI.isDestroyed()) {
            String str3 = LuckyMoneyNewPrepareUI.f137548r2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[refreshViewByConfigAndSourceMac] isFinishing() || isDestroyed()", null);
            return;
        }
        luckyMoneyNewPrepareUI.h7(false);
        String stringExtra = luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            j13.m.ma().ga().g();
        } else if (luckyMoneyNewPrepareUI.Z == 3) {
            j13.m.ma().fa().g();
        } else {
            ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (!com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                j13.m.ma().aa().g();
            }
        }
        luckyMoneyNewPrepareUI.m7();
        if (nt0.b2.Q(luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username"))) {
            luckyMoneyNewPrepareUI.f137599x0 = j13.m.ma().ga().c();
        } else if (luckyMoneyNewPrepareUI.Z == 3) {
            luckyMoneyNewPrepareUI.f137599x0 = j13.m.ma().fa().c();
        } else {
            ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (!com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                luckyMoneyNewPrepareUI.f137599x0 = j13.m.ma().aa().c();
            }
        }
        luckyMoneyNewPrepareUI.X6();
        com.tencent.mm.plugin.luckymoney.model.m mVar = luckyMoneyNewPrepareUI.f137599x0;
        if (mVar == null) {
            luckyMoneyNewPrepareUI.n7(null);
            return;
        }
        em3 em3Var = mVar.f136781a;
        if (em3Var != null) {
            luckyMoneyNewPrepareUI.K1 = em3Var != null ? em3Var.f398314y : 0;
            String str4 = "";
            if (em3Var == null || (str = em3Var.f398312w) == null) {
                str = "";
            }
            luckyMoneyNewPrepareUI.L1 = str;
            if (em3Var != null && (str2 = em3Var.f398313x) != null) {
                str4 = str2;
            }
            luckyMoneyNewPrepareUI.M1 = str4;
        }
        luckyMoneyNewPrepareUI.n7(em3Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 10);
    }
}
