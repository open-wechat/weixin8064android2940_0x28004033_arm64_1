package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class q0 implements DialogInterface.OnClickListener {
    public q0(r0 r0Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameClickListener", "resumeDownloadTask not wifi, user cancel", null);
    }
}
