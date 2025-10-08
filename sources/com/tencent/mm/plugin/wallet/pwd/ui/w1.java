package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class w1 implements DialogInterface.OnCancelListener {
    public w1(WalletPasswordSettingUI walletPasswordSettingUI) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "mChangeMobileRemitSwDialog onCancel", null);
    }
}
