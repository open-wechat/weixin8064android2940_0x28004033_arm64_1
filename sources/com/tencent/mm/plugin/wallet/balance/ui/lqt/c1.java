package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;

/* loaded from: classes10.dex */
public class c1 implements mq4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168095a;

    public c1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168095a = walletLqtDetailUI;
    }

    @Override // mq4.i
    public void onKindaBusinessCallback(Intent intent) {
        String stringExtra = intent.getStringExtra("dataSource");
        String stringExtra2 = intent.getStringExtra("cmdWord");
        if (stringExtra.equals("LQTRedeemUseCase")) {
            if (!stringExtra2.equals("onAlertResetPwd")) {
                stringExtra2.equals("updateWalletLQTBalance");
                return;
            }
            int i16 = WalletLqtDetailUI.L1;
            com.tencent.mm.wallet_core.b.a().getClass();
            ((mq4.p) bv4.n0.c(mq4.p.class)).startResetPwdUseCase(this.f168095a, null);
        }
    }
}
