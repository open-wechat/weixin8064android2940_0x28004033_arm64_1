package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes10.dex */
public class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f168511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168512e;

    public y(WalletBalanceFetchUI walletBalanceFetchUI, t4 t4Var) {
        this.f168512e = walletBalanceFetchUI;
        this.f168511d = t4Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        this.f168511d.onMMMenuItemSelected(menuItem, i16);
        this.f168512e.Q.c();
    }
}
