package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.ui.wj;

/* loaded from: classes6.dex */
public final class p2 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f129833d;

    public p2(View view) {
        this.f129833d = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        View overlayView = this.f129833d;
        kotlin.jvm.internal.o.f(overlayView, "$overlayView");
        wj.c(overlayView);
    }
}
