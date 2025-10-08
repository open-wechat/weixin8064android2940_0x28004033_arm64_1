package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class i implements DialogInterface.OnClickListener {
    public i(j jVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.cancel();
    }
}
