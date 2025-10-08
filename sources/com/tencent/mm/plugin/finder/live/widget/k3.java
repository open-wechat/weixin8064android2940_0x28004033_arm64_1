package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes9.dex */
public final class k3 implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f112288d;

    /* renamed from: e */
    public final /* synthetic */ o3 f112289e;

    public k3(View view, o3 o3Var) {
        this.f112288d = view;
        this.f112289e = o3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f112288d.removeOnAttachStateChangeListener(this);
        this.f112289e.f();
    }
}
