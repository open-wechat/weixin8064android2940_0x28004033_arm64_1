package com.tencent.mm.ui.contact.item;

import android.widget.PopupWindow;

/* loaded from: classes.dex */
public final class m1 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f193972d;

    public m1(q1 q1Var) {
        this.f193972d = q1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f193972d.E = null;
    }
}
