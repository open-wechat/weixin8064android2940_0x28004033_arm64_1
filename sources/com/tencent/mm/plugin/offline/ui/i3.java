package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class i3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f143837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(j3 j3Var) {
        super(false);
        this.f143837d = j3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        j3 j3Var = this.f143837d;
        j3Var.f143844g.V1 = false;
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(17);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_F2F_COLLECT_STRING_SYNC;
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC;
        if (aVarG.d(y2Var, y2Var2)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(y2Var, y2Var2);
            j3Var.f143963d.setVisibility(8);
            j3Var.f143964e.setVisibility(8);
            j3Var.f143965f.setVisibility(8);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_FACING_REDDOT_WORDING_STRING_SYNC, "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14396, 3);
        }
        boolean zW = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w();
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = j3Var.f143844g;
        if (zW) {
            walletOfflineCoinPurseUI.getClass();
            com.tencent.mm.wallet_core.ui.r1.s0(32, 1);
            mq4.z.j(walletOfflineCoinPurseUI, walletOfflineCoinPurseUI.N1);
        } else {
            pb0.a3 a3Var = (pb0.a3) bv4.n0.c(pb0.a3.class);
            a3Var.f326236t.f(walletOfflineCoinPurseUI, 4, ((WalletBaseUI) walletOfflineCoinPurseUI).mNetSceneMgr, new h3(this), false, 1006, false);
            walletOfflineCoinPurseUI.doSceneForceProgress(new pf4.j(1, "collect"));
        }
    }
}
