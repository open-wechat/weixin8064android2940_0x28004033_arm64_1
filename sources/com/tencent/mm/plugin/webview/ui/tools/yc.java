package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class yc implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f177496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f177497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ed f177498f;

    public yc(ed edVar, View view, float f16) {
        this.f177498f = edVar;
        this.f177496d = view;
        this.f177497e = f16;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view = this.f177496d;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewParent parent = view.getParent();
        ed edVar = this.f177498f;
        edVar.s(this.f177497e + ((parent == null || view.getVisibility() == 8) ? 0.0f : view.getMeasuredHeight() / edVar.f174069d.getMMDensity()));
    }
}
