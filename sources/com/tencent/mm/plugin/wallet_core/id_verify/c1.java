package com.tencent.mm.plugin.wallet_core.id_verify;

import android.widget.CompoundButton;

/* loaded from: classes10.dex */
public class c1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ WalletRealNameVerifyUI f169327a;

    public c1(WalletRealNameVerifyUI walletRealNameVerifyUI) {
        this.f169327a = walletRealNameVerifyUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        WalletRealNameVerifyUI walletRealNameVerifyUI = this.f169327a;
        if (z16) {
            walletRealNameVerifyUI.f169215i.setEnabled(true);
            walletRealNameVerifyUI.f169215i.setClickable(true);
        } else {
            walletRealNameVerifyUI.f169215i.setEnabled(false);
            walletRealNameVerifyUI.f169215i.setClickable(false);
        }
    }
}
