package com.tencent.mm.plugin.finder.assist;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class n1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnDismissListener f96930d;

    public n1(DialogInterface.OnDismissListener onDismissListener) {
        this.f96930d = onDismissListener;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        DialogInterface.OnDismissListener onDismissListener = this.f96930d;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }
}
