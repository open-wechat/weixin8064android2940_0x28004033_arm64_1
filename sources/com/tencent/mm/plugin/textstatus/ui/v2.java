package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;

/* loaded from: classes9.dex */
public final class v2 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f164390d;

    public v2(e3 e3Var) {
        this.f164390d = e3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        e3 e3Var = this.f164390d;
        com.tencent.mm.sdk.platformtools.m2.j(e3Var.f163923e, "onViewAttachedToWindow() called with: v = " + v16, null);
        e3Var.p(v16);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        e3 e3Var = this.f164390d;
        com.tencent.mm.sdk.platformtools.m2.j(e3Var.f163923e, "onViewDetachedFromWindow() called with: v = " + v16, null);
        e3Var.Z = true;
        e3Var.d();
    }
}
