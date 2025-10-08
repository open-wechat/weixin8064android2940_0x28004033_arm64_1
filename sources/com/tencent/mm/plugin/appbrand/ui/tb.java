package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;

/* loaded from: classes3.dex */
public final class tb implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a */
    public final /* synthetic */ AppBrandVideoPreviewUI f85004a;

    public tb(AppBrandVideoPreviewUI appBrandVideoPreviewUI) {
        this.f85004a = appBrandVideoPreviewUI;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i16) {
        if ((i16 & 4) == 0) {
            AppBrandVideoPreviewUI appBrandVideoPreviewUI = this.f85004a;
            View decorView = appBrandVideoPreviewUI.getWindow().getDecorView();
            appBrandVideoPreviewUI.getClass();
            decorView.setSystemUiVisibility(1280);
        }
    }
}
