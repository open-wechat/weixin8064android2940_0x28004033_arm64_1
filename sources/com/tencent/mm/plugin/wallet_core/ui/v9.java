package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class v9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletVerifyIdCardUI f170660d;

    public v9(WalletVerifyIdCardUI walletVerifyIdCardUI) {
        this.f170660d = walletVerifyIdCardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f170660d.finish();
        return false;
    }
}
