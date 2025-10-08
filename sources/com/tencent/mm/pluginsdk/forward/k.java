package com.tencent.mm.pluginsdk.forward;

import android.widget.PopupWindow;

/* loaded from: classes6.dex */
public final class k implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f178500d;

    public k(m mVar) {
        this.f178500d = mVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f178500d.f178509g = null;
    }
}
