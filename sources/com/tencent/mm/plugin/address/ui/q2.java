package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class q2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletMultiRcptSelectUI f70245d;

    public q2(WalletMultiRcptSelectUI walletMultiRcptSelectUI) {
        this.f70245d = walletMultiRcptSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = WalletMultiRcptSelectUI.f70114m;
        this.f70245d.N6();
        return true;
    }
}
