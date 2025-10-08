package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;

/* loaded from: classes6.dex */
public class z6 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f177531d;

    public z6(a6 a6Var) {
        this.f177531d = a6Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a6 a6Var = this.f177531d;
        a6Var.f173843i.f384072e = System.currentTimeMillis();
        a6Var.f173843i.a(a6Var.c().getContext());
    }
}
