package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class h3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70185d;

    public h3(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70185d = walletSelectAddrUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletSelectAddrUI walletSelectAddrUI = this.f70185d;
        walletSelectAddrUI.setResult(0);
        walletSelectAddrUI.finish();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSelectAddrUI", "[setResult] Cancel, Back", null);
        return true;
    }
}
