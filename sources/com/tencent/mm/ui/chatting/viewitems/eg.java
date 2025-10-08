package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes9.dex */
public class eg implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ dg f190932d;

    /* renamed from: e */
    public final /* synthetic */ x74.b f190933e;

    public eg(dg dgVar, x74.b bVar) {
        this.f190932d = dgVar;
        this.f190933e = bVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        dg.c(this.f190932d.f190812b, this.f190933e.f421290e);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
