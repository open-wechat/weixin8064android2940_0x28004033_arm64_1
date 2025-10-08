package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g1 implements DialogInterface.OnClickListener {
    public g1(WalletRealNameVerifyUI walletRealNameVerifyUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameVerifyUI", "NetSceneRealNameVerify dialog lCancel", null);
        rf4.y0.a(0);
    }
}
