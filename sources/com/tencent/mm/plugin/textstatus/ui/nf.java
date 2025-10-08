package com.tencent.mm.plugin.textstatus.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class nf implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusTransparentActivity f164206d;

    public nf(TextStatusTransparentActivity textStatusTransparentActivity) {
        this.f164206d = textStatusTransparentActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f164206d.finish();
    }
}
