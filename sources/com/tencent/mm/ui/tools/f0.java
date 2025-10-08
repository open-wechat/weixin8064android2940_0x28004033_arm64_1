package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class f0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddFavoriteUI f197112d;

    public f0(AddFavoriteUI addFavoriteUI) {
        this.f197112d = addFavoriteUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f197112d.finish();
    }
}
