package com.tencent.mm.plugin.walletlock.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLockSettingUI f171362d;

    public b(WalletLockSettingUI walletLockSettingUI) {
        this.f171362d = walletLockSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletLockSettingUI walletLockSettingUI = this.f171362d;
        if (walletLockSettingUI.f171356p) {
            walletLockSettingUI.M6(0, 4, "user cancel setting wallet lock");
        } else {
            walletLockSettingUI.finish();
        }
        return false;
    }
}
