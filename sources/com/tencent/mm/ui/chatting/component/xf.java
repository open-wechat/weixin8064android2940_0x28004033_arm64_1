package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class xf implements DialogInterface.OnClickListener {
    public xf(bg bgVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
