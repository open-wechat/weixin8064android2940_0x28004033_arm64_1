package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class u3 implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (dialogInterface != null) {
            dialogInterface.cancel();
        }
    }
}
