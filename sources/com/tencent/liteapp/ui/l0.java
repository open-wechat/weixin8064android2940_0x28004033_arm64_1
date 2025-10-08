package com.tencent.liteapp.ui;

import android.view.View;

/* loaded from: classes12.dex */
public class l0 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27724d;

    public l0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI) {
        this.f27724d = wxaLiteAppTransparentUI;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "content view attach to Window", new Object[0]);
        int i16 = WxaLiteAppTransparentUI.f27605p0;
        this.f27724d.M6();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
