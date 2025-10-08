package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public final class qn implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f138731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn f138732e;

    public qn(View view, rn rnVar) {
        this.f138731d = view;
        this.f138732e = rnVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        rn rnVar = this.f138732e;
        View view = this.f138731d;
        view.postDelayed(new pn(rnVar, view), 175L);
    }
}
