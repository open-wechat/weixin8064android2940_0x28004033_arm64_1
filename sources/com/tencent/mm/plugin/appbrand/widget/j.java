package com.tencent.mm.plugin.appbrand.widget;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes8.dex */
public class j extends ViewOutlineProvider {
    public j(AppBrandPipContainerView appBrandPipContainerView) {
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), AppBrandPipContainerView.f85727t1);
    }
}
