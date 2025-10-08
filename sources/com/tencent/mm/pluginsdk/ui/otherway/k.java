package com.tencent.mm.pluginsdk.ui.otherway;

import android.widget.PopupWindow;

/* loaded from: classes6.dex */
public final class k implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180539d;

    public k(t tVar) {
        this.f180539d = tVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f180539d.f180577m = null;
    }
}
