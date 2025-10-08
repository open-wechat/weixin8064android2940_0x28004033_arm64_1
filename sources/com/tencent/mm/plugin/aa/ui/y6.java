package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes10.dex */
public class y6 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68676a;

    public y6(PaylistAAUI paylistAAUI) {
        this.f68676a = paylistAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "onClick() mBottomTipTv", null);
        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
        PaylistAAUI paylistAAUI = this.f68676a;
        if (!pVar.startWalletBalanceEntryUseCase(paylistAAUI)) {
            Intent intent = new Intent();
            intent.putExtra("key_scene_balance_manager", 0);
            oq4.l.j(paylistAAUI, "wallet", ".balance.ui.WalletBalanceManagerUI", intent, null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 4, Integer.valueOf(paylistAAUI.R));
    }
}
