package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;

/* loaded from: classes6.dex */
public final class w implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f177417d;

    public w(d0 d0Var) {
        this.f177417d = d0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        d0 d0Var = this.f177417d;
        d0Var.f176988d.f384072e = System.currentTimeMillis();
        d0Var.f176988d.a(d0Var.d());
    }
}
