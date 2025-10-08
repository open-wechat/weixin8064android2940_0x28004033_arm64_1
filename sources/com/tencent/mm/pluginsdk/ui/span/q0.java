package com.tencent.mm.pluginsdk.ui.span;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class q0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnDismissListener f180811d;

    public q0(DialogInterface.OnDismissListener onDismissListener) {
        this.f180811d = onDismissListener;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        DialogInterface.OnDismissListener onDismissListener = this.f180811d;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }
}
