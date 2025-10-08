package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class t4 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4 f176717d;

    public t4(u4 u4Var) {
        this.f176717d = u4Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.ime());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "onApplyWindowInsets %s, %s , %s ", insets, Boolean.valueOf(windowInsets.isVisible(WindowInsets.Type.ime())), windowInsets);
        boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.ime());
        if (eo.e0.h()) {
            zIsVisible = zIsVisible || windowInsets.isVisible(256);
        }
        u4 u4Var = this.f176717d;
        WindowInsets rootWindowInsets = u4Var.f176743d.getRootWindowInsets();
        if (rootWindowInsets == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewKeyboardLinearLayout", "onApplyWindowInsets getRootWindowInsets null and ignore", null);
            return windowInsets;
        }
        if (zIsVisible) {
            u4Var.f176743d.f173717n = true;
            int systemWindowInsetBottom = rootWindowInsets.getSystemWindowInsetBottom();
            if (WebViewKeyboardLinearLayout.f173715t.booleanValue()) {
                Insets insets2 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
                Insets insetsMax = Insets.max(Insets.subtract(insets, insets2), Insets.NONE);
                u4Var.f176743d.f173719p = insetsMax.bottom - insetsMax.top;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewKeyboardLinearLayout", "onApplyWindowInsets old: %s, newKbHeight: %s, navigationBarInsets: %s, diff: %s", Integer.valueOf(systemWindowInsetBottom), Integer.valueOf(u4Var.f176743d.f173719p), insets2, insetsMax);
            } else {
                u4Var.f176743d.f173719p = systemWindowInsetBottom;
            }
            u4Var.f176743d.e(-3);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewKeyboardLinearLayout", "onLayout, show keyboard!!mKBHeight: " + u4Var.f176743d.f173719p, null);
        } else {
            WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = u4Var.f176743d;
            webViewKeyboardLinearLayout.f173717n = false;
            webViewKeyboardLinearLayout.e(-2);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewKeyboardLinearLayout", "onLayout, hide keyboard!!mKBHeight: " + u4Var.f176743d.f173719p, null);
        }
        view.onApplyWindowInsets(windowInsets);
        return windowInsets;
    }
}
