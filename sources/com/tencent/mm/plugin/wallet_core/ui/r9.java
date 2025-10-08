package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class r9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f170570d;

    /* renamed from: e */
    public final /* synthetic */ WalletVerifyCodeUI f170571e;

    public r9(WalletVerifyCodeUI walletVerifyCodeUI, String str) {
        this.f170571e = walletVerifyCodeUI;
        this.f170570d = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f170571e.getContext(), this.f170570d, false);
        return true;
    }
}
