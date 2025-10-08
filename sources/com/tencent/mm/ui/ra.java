package com.tencent.mm.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class ra implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f196432d;

    public ra(y9 y9Var) {
        this.f196432d = y9Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f196432d.f199235g.removeOnAttachStateChangeListener(this);
    }
}
