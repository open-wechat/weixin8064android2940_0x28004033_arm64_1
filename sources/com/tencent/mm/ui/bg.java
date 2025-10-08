package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class bg implements DialogInterface.OnClickListener {
    public bg(hg hgVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "onDialogClick() ", null);
    }
}
