package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public final class z9 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ View f85139d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandUIMoveTaskToBackStubUI f85140e;

    public z9(View view, AppBrandUIMoveTaskToBackStubUI appBrandUIMoveTaskToBackStubUI) {
        this.f85139d = view;
        this.f85140e = appBrandUIMoveTaskToBackStubUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f85139d.getViewTreeObserver().removeOnPreDrawListener(this);
        x9 x9Var = AppBrandUIMoveTaskToBackStubUI.f84208h;
        AppBrandUIMoveTaskToBackStubUI appBrandUIMoveTaskToBackStubUI = this.f85140e;
        appBrandUIMoveTaskToBackStubUI.getContentView().postDelayed(appBrandUIMoveTaskToBackStubUI.f84212e, 300L);
        return true;
    }
}
