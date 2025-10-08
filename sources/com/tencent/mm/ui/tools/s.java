package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddFavoriteUI f197395d;

    public s(AddFavoriteUI addFavoriteUI) {
        this.f197395d = addFavoriteUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f197395d.finish();
    }
}
