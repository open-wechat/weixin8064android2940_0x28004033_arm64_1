package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b3 implements DialogInterface.OnClickListener {
    public b3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "NetSceneRealNameVerify dialog lCancel", null);
        rf4.y0.a(0);
    }
}
