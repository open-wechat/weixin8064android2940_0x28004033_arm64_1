package com.tencent.mm.plugin.appbrand.jsapi;

import android.view.View;

/* loaded from: classes6.dex */
public class ed implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f76076d;

    public ed(wc wcVar) {
        this.f76076d = wcVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f76076d.f78794c.T1().M.a(this.f76076d.f78800i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f76076d.f78794c.T1().M.c(this.f76076d.f78800i);
    }
}
