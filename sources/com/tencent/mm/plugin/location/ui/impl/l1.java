package com.tencent.mm.plugin.location.ui.impl;

import android.view.ViewTreeObserver;

/* loaded from: classes10.dex */
public class l1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136168d;

    public l1(w1 w1Var) {
        this.f136168d = w1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        w1 w1Var = this.f136168d;
        w1Var.f136248n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        PickPoi pickPoi = w1Var.f136248n;
        pickPoi.f136034f.clearAnimation();
        pickPoi.f136034f.startAnimation(pickPoi.f136033e);
    }
}
