package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class p2 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f77141a;

    public p2(c3 c3Var, DialogInterface.OnCancelListener onCancelListener) {
        this.f77141a = onCancelListener;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        DialogInterface.OnCancelListener onCancelListener = this.f77141a;
        if (onCancelListener != null) {
            onCancelListener.onCancel(null);
        }
    }
}
