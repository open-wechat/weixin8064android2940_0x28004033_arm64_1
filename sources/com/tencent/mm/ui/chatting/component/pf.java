package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class pf implements DialogInterface.OnClickListener {
    public pf(qf qfVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.recordSelect.RecordSelectComponent", "exceed max size, click i know", null);
    }
}
