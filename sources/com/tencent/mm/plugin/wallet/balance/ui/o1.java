package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes10.dex */
public class o1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168470d;

    public o1(WalletBalanceSaveUI walletBalanceSaveUI) {
        this.f168470d = walletBalanceSaveUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f168470d;
        ye4.d dVar = walletBalanceSaveUI.f167816u;
        if (dVar == null) {
            return;
        }
        dVar.c();
        walletBalanceSaveUI.f167805g = null;
        walletBalanceSaveUI.Q6();
    }
}
