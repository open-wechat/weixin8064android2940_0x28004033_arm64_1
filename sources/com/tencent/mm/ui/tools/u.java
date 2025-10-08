package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddFavoriteUI f197429d;

    public u(AddFavoriteUI addFavoriteUI) {
        this.f197429d = addFavoriteUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f197429d.finish();
    }
}
