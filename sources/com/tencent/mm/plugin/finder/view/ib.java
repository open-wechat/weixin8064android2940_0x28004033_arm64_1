package com.tencent.mm.plugin.finder.view;

import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class ib implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PopupWindow.OnDismissListener f124342d;

    public ib(PopupWindow.OnDismissListener onDismissListener) {
        this.f124342d = onDismissListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        nb nbVar = nb.f124668a;
        tw4.d5 d5Var = nb.f124670c;
        boolean z16 = false;
        if (d5Var != null && d5Var.isShowing()) {
            z16 = true;
        }
        if (z16) {
            tw4.d5 d5Var2 = nb.f124670c;
            if (d5Var2 != null) {
                d5Var2.dismiss();
            }
            nb.f124670c = null;
        }
        this.f124342d.onDismiss();
    }
}
