package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.widget.PopupWindow;

/* loaded from: classes.dex */
public final class o implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f196171d;

    public o(q qVar) {
        this.f196171d = qVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f196171d.f196178e = null;
    }
}
