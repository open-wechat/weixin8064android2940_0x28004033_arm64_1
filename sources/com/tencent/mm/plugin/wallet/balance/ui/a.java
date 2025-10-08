package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBalanceFetchPwdInputUI f167833d;

    public a(WalletBalanceFetchPwdInputUI walletBalanceFetchPwdInputUI) {
        this.f167833d = walletBalanceFetchPwdInputUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f167833d.finish();
    }
}
