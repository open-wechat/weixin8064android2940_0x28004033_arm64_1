package com.tencent.liteapp.ui;

import android.view.View;

/* loaded from: classes12.dex */
public class e1 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27671d;

    public e1(WxaLiteAppUI wxaLiteAppUI) {
        this.f27671d = wxaLiteAppUI;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "content view attach to Window", new Object[0]);
        this.f27671d.T6();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
