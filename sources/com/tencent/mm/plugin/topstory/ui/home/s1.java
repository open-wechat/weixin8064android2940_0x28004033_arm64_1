package com.tencent.mm.plugin.topstory.ui.home;

import android.widget.PopupWindow;

/* loaded from: classes6.dex */
public final class s1 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f165099d;

    public s1(di5.a aVar) {
        this.f165099d = aVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f165099d.invoke();
    }
}
