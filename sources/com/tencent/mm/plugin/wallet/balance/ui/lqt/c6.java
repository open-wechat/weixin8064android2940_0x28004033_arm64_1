package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.CompoundButton;

/* loaded from: classes10.dex */
public class c6 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168102a;

    public c6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168102a = walletLqtSaveFetchUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168102a;
        if (z16) {
            int i16 = WalletLqtSaveFetchUI.L1;
            walletLqtSaveFetchUI.Q6(true);
        } else {
            int i17 = WalletLqtSaveFetchUI.L1;
            walletLqtSaveFetchUI.Q6(false);
        }
    }
}
