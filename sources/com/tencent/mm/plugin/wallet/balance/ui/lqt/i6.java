package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i6 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168192a;

    public i6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168192a = walletLqtSaveFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168192a;
        if (z16) {
            if (walletLqtSaveFetchUI.T == 2) {
                walletLqtSaveFetchUI.I.postDelayed(new v6(walletLqtSaveFetchUI), 100L);
            }
        } else {
            walletLqtSaveFetchUI.I.scrollTo(0, 0);
            if (walletLqtSaveFetchUI.T == 2 && x8.K0(walletLqtSaveFetchUI.f168032i.getText())) {
                walletLqtSaveFetchUI.H.removeAllViews();
            }
        }
    }
}
