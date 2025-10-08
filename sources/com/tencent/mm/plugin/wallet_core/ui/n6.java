package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class n6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170483d;

    public n6(WalletOrderInfoOldUI walletOrderInfoOldUI) {
        this.f170483d = walletOrderInfoOldUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f170483d.T6();
        return true;
    }
}
