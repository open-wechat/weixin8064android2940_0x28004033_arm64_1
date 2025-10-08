package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class h6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f95495d;

    public h6(FavTagEditUI favTagEditUI) {
        this.f95495d = favTagEditUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f95495d.finish();
    }
}
