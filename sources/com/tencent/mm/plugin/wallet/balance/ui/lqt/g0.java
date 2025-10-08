package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtCheckPwdInputDialogUI f168159d;

    public g0(WalletLqtCheckPwdInputDialogUI walletLqtCheckPwdInputDialogUI) {
        this.f168159d = walletLqtCheckPwdInputDialogUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f168159d.finish();
    }
}
