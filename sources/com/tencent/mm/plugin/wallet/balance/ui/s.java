package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168482d;

    public s(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f168482d = walletBalanceFetchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        WalletBalanceFetchUI walletBalanceFetchUI = this.f168482d;
        intent.putExtra("rawUrl", walletBalanceFetchUI.getString(R.string.klr));
        intent.putExtra("showShare", false);
        com.tencent.mm.wallet_core.ui.r1.W(walletBalanceFetchUI.getContext(), intent);
        dialogInterface.dismiss();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16398, walletBalanceFetchUI.M, 3, "", "");
    }
}
