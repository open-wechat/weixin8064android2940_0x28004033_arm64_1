package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes8.dex */
public final class v0 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ w0 f85995d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.widget.c0 f85996e;

    /* renamed from: f */
    public final /* synthetic */ AnimatorListenerAdapter f85997f;

    /* renamed from: g */
    public final /* synthetic */ boolean f85998g;

    public v0(w0 w0Var, com.tencent.mm.plugin.appbrand.widget.c0 c0Var, AnimatorListenerAdapter animatorListenerAdapter, boolean z16) {
        this.f85995d = w0Var;
        this.f85996e = c0Var;
        this.f85997f = animatorListenerAdapter;
        this.f85998g = z16;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        w0 w0Var = this.f85995d;
        w0Var.f86001b.s(this.f85996e, this.f85997f, this.f85998g);
        com.tencent.mm.plugin.appbrand.widget.q qVar = w0Var.f86000a.f70478r;
        if (qVar != null) {
            qVar.removeOnAttachStateChangeListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }
}
