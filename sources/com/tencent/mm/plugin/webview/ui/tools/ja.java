package com.tencent.mm.plugin.webview.ui.tools;

import android.view.accessibility.AccessibilityManager;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class ja implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174821a;

    public ja(WebViewUI webViewUI) {
        this.f174821a = webViewUI;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z16) {
        WebViewUI webViewUI = this.f174821a;
        com.tencent.mm.plugin.webview.permission.v vVar = webViewUI.f173794t1;
        if (vVar == null || vVar.c() == null || !webViewUI.f173794t1.c().f(413)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("isAccessibilityMode", Boolean.valueOf(z16));
        webViewUI.C1.g0().n("onAccessibilityStateChange", map);
    }
}
