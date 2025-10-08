package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q4 implements DialogInterface.OnClickListener {
    public q4(s4 s4Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "onDialogClick()", null);
    }
}
