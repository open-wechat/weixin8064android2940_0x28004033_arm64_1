package com.tencent.mm.plugin.wallet.balance.ui;

/* loaded from: classes10.dex */
public class j1 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f167878a;

    public j1(WalletBalanceSaveUI walletBalanceSaveUI) {
        this.f167878a = walletBalanceSaveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f167878a;
        if (!z16) {
            walletBalanceSaveUI.f167809n.scrollTo(0, 0);
        } else {
            int i16 = WalletBalanceSaveUI.B;
            walletBalanceSaveUI.getClass();
        }
    }
}
