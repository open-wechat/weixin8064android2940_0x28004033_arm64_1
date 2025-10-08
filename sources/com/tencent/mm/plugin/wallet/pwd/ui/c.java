package com.tencent.mm.plugin.wallet.pwd.ui;

/* loaded from: classes9.dex */
public class c implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ WalletBalancePrivacyCheckBoxPreference f168963a;

    public c(WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference) {
        this.f168963a = walletBalancePrivacyCheckBoxPreference;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        WalletBalancePrivacyCheckBoxPreference walletBalancePrivacyCheckBoxPreference = this.f168963a;
        com.tencent.mm.ui.base.preference.q0 q0Var = walletBalancePrivacyCheckBoxPreference.f186181e;
        if (q0Var == null) {
            return;
        }
        q0Var.a(walletBalancePrivacyCheckBoxPreference, boolValueOf);
    }
}
