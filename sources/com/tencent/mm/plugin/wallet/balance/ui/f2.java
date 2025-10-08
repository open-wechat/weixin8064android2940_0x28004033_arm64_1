package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class f2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectBankcardModeUI f167861d;

    public f2(WalletSelectBankcardModeUI walletSelectBankcardModeUI) {
        this.f167861d = walletSelectBankcardModeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletSelectBankcardModeUI walletSelectBankcardModeUI = this.f167861d;
        walletSelectBankcardModeUI.setResult(0);
        walletSelectBankcardModeUI.finish();
        return true;
    }
}
