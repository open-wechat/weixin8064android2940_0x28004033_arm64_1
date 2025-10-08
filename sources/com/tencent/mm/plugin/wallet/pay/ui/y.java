package com.tencent.mm.plugin.wallet.pay.ui;

import y45.u1;

/* loaded from: classes10.dex */
public class y implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletPayDeductUI f168804a;

    public y(WalletPayDeductUI walletPayDeductUI) {
        this.f168804a = walletPayDeductUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        WalletPayDeductUI walletPayDeductUI = this.f168804a;
        walletPayDeductUI.N6(z16);
        if (walletPayDeductUI.f168676f != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z16 ? 1 : 2);
            objArr[1] = walletPayDeductUI.f168676f.f169643e;
            g0Var.c(15379, objArr);
        }
    }
}
