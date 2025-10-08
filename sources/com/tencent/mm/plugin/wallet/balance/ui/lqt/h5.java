package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.RelativeLayout;

/* loaded from: classes6.dex */
public class h5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtSaveFetchFinishUI f168179d;

    public h5(WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI) {
        this.f168179d = walletLqtSaveFetchFinishUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI = this.f168179d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) walletLqtSaveFetchFinishUI.f168024q.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        layoutParams.removeRule(12);
        walletLqtSaveFetchFinishUI.f168024q.setLayoutParams(layoutParams);
    }
}
