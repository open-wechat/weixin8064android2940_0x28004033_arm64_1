package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168622d;

    public q(WalletBankcardManageUI walletBankcardManageUI) {
        this.f168622d = walletBankcardManageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        i1 i1Var = new i1((Context) this.f168622d.getContext(), 1, false);
        i1Var.f198461i = new o(this);
        i1Var.f198469q = new p(this);
        i1Var.u();
        return false;
    }
}
