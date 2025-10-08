package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLockCheckPwdUI f168965d;

    public c1(WalletLockCheckPwdUI walletLockCheckPwdUI) {
        this.f168965d = walletLockCheckPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLockCheckPwdUI", "cancel by BackBtn", null);
        int i16 = WalletLockCheckPwdUI.f168889o;
        this.f168965d.L6(-1, 4);
        return true;
    }
}
