package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class t1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtDetailUI f168353d;

    public t1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168353d = walletLqtDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f168353d, 1, false);
        i1Var.f198461i = new q1(this);
        i1Var.f198469q = new s1(this);
        i1Var.u();
        return false;
    }
}
