package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f95560d;

    public l1(DialogInterface.OnClickListener onClickListener) {
        this.f95560d = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        DialogInterface.OnClickListener onClickListener = this.f95560d;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -1);
        }
    }
}
