package com.tencent.mm.plugin.webview.ui.tools;

import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Field;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class ea implements Runnable {
    public ea(WebViewUI webViewUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (WebViewUI.f173741m3 <= 0) {
            HashSet hashSet = com.tencent.mm.sdk.platformtools.b.f181979a;
            try {
                com.tencent.mm.sdk.platformtools.m2.j("AccessibilityUtil", "recoverAccessibilityEnable", null);
                AccessibilityManager accessibilityManager = (AccessibilityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("accessibility");
                boolean zIsEnabled = accessibilityManager.isEnabled();
                Field declaredField = AccessibilityManager.class.getDeclaredField("mIsHighTextContrastEnabled");
                declaredField.setAccessible(true);
                boolean zBooleanValue = ((Boolean) declaredField.get(accessibilityManager)).booleanValue();
                com.tencent.mm.sdk.platformtools.m2.j("AccessibilityUtil", "recoverAccessibilityEnable enabledNow = " + zIsEnabled, null);
                if (!zIsEnabled) {
                    com.tencent.mm.sdk.platformtools.b.b(accessibilityManager, zBooleanValue);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.j("AccessibilityUtil", "enableAccessibility failed -> " + th6.getMessage(), null);
            }
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "now force sync the cookie between ram and db", null);
            com.tencent.xweb.d.g().flush();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "syncCookie, error:%s", e16);
        }
    }
}
