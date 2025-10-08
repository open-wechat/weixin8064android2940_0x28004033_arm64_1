package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class j1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f95524d;

    public j1(DialogInterface.OnClickListener onClickListener) {
        this.f95524d = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        DialogInterface.OnClickListener onClickListener = this.f95524d;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -1);
        }
    }
}
