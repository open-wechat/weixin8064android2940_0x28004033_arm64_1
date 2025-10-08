package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class xa implements DialogInterface.OnClickListener {
    public xa(FavoriteIndexUI favoriteIndexUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
