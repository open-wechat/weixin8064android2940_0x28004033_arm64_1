package com.tencent.mm.plugin.multitalk.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class i implements DialogInterface.OnClickListener {
    public i(MultiTalkMainUI multiTalkMainUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
