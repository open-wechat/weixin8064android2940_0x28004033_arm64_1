package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class q1 implements DialogInterface.OnClickListener {
    public q1(WalletPasswordSettingUI walletPasswordSettingUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "RealnameVerifyUtil cancel", null);
    }
}
