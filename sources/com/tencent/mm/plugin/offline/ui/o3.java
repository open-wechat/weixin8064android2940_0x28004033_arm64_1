package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class o3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f143892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var) {
        super(false);
        this.f143892d = p3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "click qr reward", null);
        p3 p3Var = this.f143892d;
        p3Var.f143896g.V1 = false;
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(19);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = p3Var.f143896g;
        g0Var.c(14021, 5, Integer.valueOf(walletOfflineCoinPurseUI.N1));
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_QR_REWARD_STRING_SYNC;
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC;
        if (aVarG.d(y2Var, y2Var2)) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(y2Var, y2Var2);
            p3Var.f143963d.setVisibility(8);
        }
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
            oq4.l.h(walletOfflineCoinPurseUI.getContext(), "collect", ".reward.ui.QrRewardMainUI");
            return;
        }
        pb0.a3 a3Var = (pb0.a3) bv4.n0.c(pb0.a3.class);
        a3Var.f326236t.f(walletOfflineCoinPurseUI, 4, ((WalletBaseUI) walletOfflineCoinPurseUI).mNetSceneMgr, new n3(this), false, 1006, false);
        walletOfflineCoinPurseUI.doSceneForceProgress(new pf4.j(1, "reward"));
    }
}
