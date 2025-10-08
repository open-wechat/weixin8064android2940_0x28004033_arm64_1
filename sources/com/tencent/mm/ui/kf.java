package com.tencent.mm.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes9.dex */
public class kf implements View.OnApplyWindowInsetsListener {

    /* renamed from: d */
    public final /* synthetic */ lf f195879d;

    public kf(lf lfVar) {
        this.f195879d = lfVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (windowInsets == null) {
            return windowInsets;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "OnApplyWindowInsetsListener %s", windowInsets);
        windowInsets.consumeSystemWindowInsets();
        lf lfVar = this.f195879d;
        ((HomeUI) lfVar.f195928g.f185437b).t(lfVar.f195926e, windowInsets.getSystemWindowInsetTop(), new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom()), lfVar.f195927f);
        return windowInsets;
    }
}
