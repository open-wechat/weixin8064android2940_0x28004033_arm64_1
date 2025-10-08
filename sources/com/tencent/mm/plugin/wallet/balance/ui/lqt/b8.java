package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class b8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtSimpleCheckPwdUI f168092d;

    public b8(WalletLqtSimpleCheckPwdUI walletLqtSimpleCheckPwdUI) {
        this.f168092d = walletLqtSimpleCheckPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168092d.finish();
        return false;
    }
}
