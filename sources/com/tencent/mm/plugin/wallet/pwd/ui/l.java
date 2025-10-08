package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletDelayTransferSettingUI f169010d;

    public l(WalletDelayTransferSettingUI walletDelayTransferSettingUI) {
        this.f169010d = walletDelayTransferSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletDelayTransferSettingUI walletDelayTransferSettingUI = this.f169010d;
        com.tencent.mm.wallet_core.ui.r1.Y(walletDelayTransferSettingUI.getContext(), walletDelayTransferSettingUI.f168836s, false);
        return false;
    }
}
