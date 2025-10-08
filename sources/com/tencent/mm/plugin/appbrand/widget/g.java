package com.tencent.mm.plugin.appbrand.widget;

import android.view.View;

/* loaded from: classes8.dex */
public final class g implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f85881d;

    /* renamed from: e */
    public final /* synthetic */ h f85882e;

    public g(View view, h hVar) {
        this.f85881d = view;
        this.f85882e = hVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f85881d.removeOnAttachStateChangeListener(this);
        h hVar = this.f85882e;
        hVar.d();
        hVar.f85884b = false;
    }
}
