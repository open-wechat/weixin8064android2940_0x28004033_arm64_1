package com.tencent.mm.plugin.wallet_core.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class p3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCheckPwdNewUI f170536d;

    public p3(WalletCheckPwdNewUI walletCheckPwdNewUI) {
        this.f170536d = walletCheckPwdNewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = WalletCheckPwdNewUI.f169942i;
        WalletCheckPwdNewUI walletCheckPwdNewUI = this.f170536d;
        walletCheckPwdNewUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCheckPwdNewUI", "close btn", null);
        if (walletCheckPwdNewUI.f169943e.onClickClose()) {
            return false;
        }
        walletCheckPwdNewUI.finish();
        return false;
    }
}
