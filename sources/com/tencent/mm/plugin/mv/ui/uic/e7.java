package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;

/* loaded from: classes9.dex */
public final class e7 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f142303d;

    public e7(q7 q7Var) {
        this.f142303d = q7Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        g8 g8Var;
        kotlin.jvm.internal.o.g(v16, "v");
        q7 q7Var = this.f142303d;
        if (q7Var.f142574e || (g8Var = q7Var.f142573d) == null) {
            return;
        }
        g8Var.a(System.currentTimeMillis(), 1, "2", 10, null);
    }
}
