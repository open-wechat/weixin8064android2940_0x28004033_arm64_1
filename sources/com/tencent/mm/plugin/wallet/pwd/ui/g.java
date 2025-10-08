package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBiometricPaySettingsUI f168984d;

    public g(WalletBiometricPaySettingsUI walletBiometricPaySettingsUI) {
        this.f168984d = walletBiometricPaySettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168984d.finish();
        return false;
    }
}
