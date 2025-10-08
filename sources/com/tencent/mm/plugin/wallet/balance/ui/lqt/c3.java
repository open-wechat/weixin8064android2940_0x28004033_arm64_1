package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class c3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168098d;

    public c3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168098d = walletLqtPlanAddUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168098d;
        ye4.d dVar = walletLqtPlanAddUI.f167967p0;
        if (dVar == null) {
            return;
        }
        dVar.c();
        WalletLqtPlanAddUI.P6(walletLqtPlanAddUI);
    }
}
