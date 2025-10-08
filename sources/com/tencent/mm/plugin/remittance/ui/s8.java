package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class s8 implements DialogInterface.OnClickListener {
    public s8(SelectRemittanceContactUI selectRemittanceContactUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "onDialogClick()", null);
    }
}
