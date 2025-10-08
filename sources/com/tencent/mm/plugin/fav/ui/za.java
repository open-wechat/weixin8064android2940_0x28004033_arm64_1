package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class za implements DialogInterface.OnClickListener {
    public za(FavoriteIndexUI favoriteIndexUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
