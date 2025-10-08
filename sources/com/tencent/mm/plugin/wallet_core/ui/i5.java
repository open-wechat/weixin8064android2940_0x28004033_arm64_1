package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class i5 implements DialogInterface.OnClickListener {
    public i5(j5 j5Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "click AlertDialog", null);
    }
}
