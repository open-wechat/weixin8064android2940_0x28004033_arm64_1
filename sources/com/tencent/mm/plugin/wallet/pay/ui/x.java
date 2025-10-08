package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.MenuItem;
import com.tencent.mm.ui.ub;

/* loaded from: classes10.dex */
public class x extends ub {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletPayDeductUI f168801e;

    public x(WalletPayDeductUI walletPayDeductUI) {
        this.f168801e = walletPayDeductUI;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) {
        WalletPayDeductUI walletPayDeductUI = this.f168801e;
        walletPayDeductUI.setResult(0);
        walletPayDeductUI.finish();
    }
}
