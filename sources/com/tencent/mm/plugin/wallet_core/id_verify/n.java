package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnClickListener {
    public n(o oVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "NetSceneTenpayBindBankcard dialog lCancel", null);
        rf4.y0.a(0);
    }
}
