package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class r2 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f77182d;

    public r2(c3 c3Var, DialogInterface.OnCancelListener onCancelListener) {
        this.f77182d = onCancelListener;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        DialogInterface.OnCancelListener onCancelListener = this.f77182d;
        if (onCancelListener != null) {
            onCancelListener.onCancel(null);
        }
    }
}
