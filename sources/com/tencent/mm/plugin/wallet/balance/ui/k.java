package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.f f167879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167880e;

    public k(WalletBalanceFetchUI walletBalanceFetchUI, rf4.f fVar) {
        this.f167880e = walletBalanceFetchUI;
        this.f167879d = fVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f167880e.getContext(), 1, false);
        i1Var.f198461i = new i(this);
        i1Var.f198469q = new j(this);
        i1Var.u();
        return true;
    }
}
