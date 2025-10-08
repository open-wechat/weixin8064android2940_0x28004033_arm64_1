package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class z1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf4.l0 f168520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168521e;

    public z1(WalletBalanceSaveUI walletBalanceSaveUI, jf4.l0 l0Var) {
        this.f168521e = walletBalanceSaveUI;
        this.f168520d = l0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        jf4.l0 l0Var = this.f168520d;
        m2.j("MicroMsg.WalletBalanceSaveUI", "click open lqt: %s", Integer.valueOf(l0Var.f279718c));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 8);
        int i17 = l0Var.f279718c;
        WalletBalanceSaveUI walletBalanceSaveUI = this.f168521e;
        if (i17 == 2) {
            walletBalanceSaveUI.f167815t = true;
            com.tencent.mm.wallet_core.ui.r1.Y(walletBalanceSaveUI.getContext(), l0Var.f279717b, true);
        } else if (i17 == 3) {
            walletBalanceSaveUI.f167815t = true;
            com.tencent.mm.wallet_core.ui.r1.d0(l0Var.f279719d, l0Var.f279717b, 0, 1000);
        }
    }
}
