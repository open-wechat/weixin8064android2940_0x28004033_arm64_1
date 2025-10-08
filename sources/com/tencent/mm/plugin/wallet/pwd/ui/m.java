package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletDelayTransferSettingUI f169017d;

    public m(WalletDelayTransferSettingUI walletDelayTransferSettingUI) {
        this.f169017d = walletDelayTransferSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f169017d.finish();
        return false;
    }
}
