package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class fb implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f195476d;

    public fb(DialogInterface.OnClickListener onClickListener) {
        this.f195476d = onClickListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.f3.b("show_wap_adviser");
        DialogInterface.OnClickListener onClickListener = this.f195476d;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, 0);
        }
    }
}
