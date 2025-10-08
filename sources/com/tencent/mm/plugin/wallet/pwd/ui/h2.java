package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class h2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletSecuritySettingUI f168993d;

    public h2(WalletSecuritySettingUI walletSecuritySettingUI) {
        this.f168993d = walletSecuritySettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168993d.finish();
        return false;
    }
}
