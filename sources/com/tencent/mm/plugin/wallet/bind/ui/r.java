package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168623d;

    public r(WalletBankcardManageUI walletBankcardManageUI) {
        this.f168623d = walletBankcardManageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f168623d.finish();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 4);
        return true;
    }
}
