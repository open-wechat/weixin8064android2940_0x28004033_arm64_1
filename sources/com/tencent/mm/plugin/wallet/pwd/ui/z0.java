package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z0 implements DialogInterface.OnClickListener {
    public z0(WalletIdCardCheckUI walletIdCardCheckUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletIdCardCheckUI", "click AlertDialog", null);
    }
}
