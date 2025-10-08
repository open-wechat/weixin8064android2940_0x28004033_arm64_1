package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class f3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardSelectUI f170233d;

    public f3(WalletCardSelectUI walletCardSelectUI) {
        this.f170233d = walletCardSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f170233d.finish();
        return true;
    }
}
