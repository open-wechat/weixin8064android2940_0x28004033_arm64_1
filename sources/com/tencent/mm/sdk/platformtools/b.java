package com.tencent.mm.sdk.platformtools;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f181979a;

    static {
        HashSet hashSet = new HashSet();
        f181979a = hashSet;
        hashSet.add("com.eg.android.AlipayGphone/com.alipay.mobile.rome.voicebroadcast.a11y.A11yService");
        hashSet.add("com.apowersoft.mirror/.service.ListenAppService");
        hashSet.add("com.tencent.android.qqdownloader/com.tencent.nucleus.manager.accessibility.YYBAccessibilityService");
        hashSet.add("com.huawei.recsys/.service.PortraitDaService");
        hashSet.add("com.samsung.android.app.sreminder/.phone.shoppingassistant.ShoppingAssistantService");
        hashSet.add("com.samsung.android.app.sreminder/.shoppingassistant.ShoppingAssistantService");
        hashSet.add("com.liuzh.quickly/.accservice.QuicklyAccService");
        hashSet.add("com.kugou.android.ringtone/.ringcommon.util.permission.accessibilitysuper.service.AccessibilitySuperService");
        hashSet.add("com.tencent.qqpinyin/.accessibility.EmotionHelperService");
        hashSet.add("com.samsung.android.bixbytouch/com.samsung.android.bixbytouch.library.shopping.ShoppingAccessibilityService");
        hashSet.add("org.autojs.autojs/com.stardust.autojs.core.accessibility.AccessibilityService");
        hashSet.add("com.whatsbug.litiaotiao/.MyAccessibilityService");
        hashSet.add("com.auto.greenskipad/com.auto.skip.service.NewTiaoGuoService");
        hashSet.add("com.hihonor.awareness/.server.pageanalysis.AccessibleInfoStuck");
        hashSet.add("com.coloros.colordirectservice/.ColorTextAccessibilityService");
        hashSet.add("com.huawei.contentsensor/.accessibility.ContentAccessibilityService");
        hashSet.add("com.huawei.hiai/.awareness.service.AwarenessAccessibilityService");
        hashSet.add("cn.litiaotiao.app/com.litiaotiao.app.LttService");
    }

    public static void a(AccessibilityManager accessibilityManager) {
        m2.j("AccessibilityUtil", "printEnabledAccessibilityServiceInfo", null);
        try {
            m2.j("AccessibilityUtil", "printEnabledAccessibilityServiceInfo enabled = " + accessibilityManager.isEnabled(), null);
            Iterator<AccessibilityServiceInfo> it = accessibilityManager.getEnabledAccessibilityServiceList(-1).iterator();
            while (it.hasNext()) {
                m2.j("AccessibilityUtil", "enabledAccessibilityServiceInfo : %s", it.next().toString());
            }
        } catch (Throwable th6) {
            m2.e("AccessibilityUtil", "printEnabledAccessibilityServiceInfo error : %s", th6.getMessage());
        }
    }

    public static void b(AccessibilityManager accessibilityManager, boolean z16) {
        try {
            m2.j("AccessibilityUtil", "recoverAccessibilityEnable", null);
            Method declaredMethod = AccessibilityManager.class.getDeclaredMethod("setStateLocked", Integer.TYPE);
            declaredMethod.setAccessible(true);
            int i16 = accessibilityManager.isTouchExplorationEnabled() ? 3 : 1;
            if (z16) {
                i16 |= 4;
            }
            declaredMethod.invoke(accessibilityManager, Integer.valueOf(i16));
            m2.j("AccessibilityUtil", "recoverAccessibilityEnable setStateLocked is invoked, flag = %d", Integer.valueOf(i16));
        } catch (Throwable th6) {
            m2.e("AccessibilityUtil", "recoverAccessibilityEnable error : %s", th6.getMessage());
        }
    }

    public static void c() {
        try {
            m2.j("AccessibilityUtil", "smartDisableAccessibility", null);
            AccessibilityManager accessibilityManager = (AccessibilityManager) a3.f181960a.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            Field declaredField = AccessibilityManager.class.getDeclaredField("mIsHighTextContrastEnabled");
            declaredField.setAccessible(true);
            boolean zBooleanValue = ((Boolean) declaredField.get(accessibilityManager)).booleanValue();
            if (!zIsEnabled) {
                b(accessibilityManager, zBooleanValue);
            }
            if (v9.f182561c) {
                m2.j("AccessibilityUtil", "isCoolassistEnv or flavor red, return", null);
                return;
            }
            String str = z.f182616a;
            Iterator<AccessibilityServiceInfo> it = accessibilityManager.getEnabledAccessibilityServiceList(1).iterator();
            while (it.hasNext()) {
                if (!f181979a.contains(it.next().getId())) {
                    m2.j("AccessibilityUtil", "has spoken service, return", null);
                    a(accessibilityManager);
                    return;
                }
            }
            if (accessibilityManager.isTouchExplorationEnabled()) {
                m2.j("AccessibilityUtil", "isTouchExplorationEnabled is true, return", null);
                return;
            }
            m2.j("AccessibilityUtil", "disableAccessibility", null);
            Method declaredMethod = AccessibilityManager.class.getDeclaredMethod("setStateLocked", Integer.TYPE);
            declaredMethod.setAccessible(true);
            int i16 = zBooleanValue ? 4 : 0;
            declaredMethod.invoke(accessibilityManager, Integer.valueOf(i16));
            m2.j("AccessibilityUtil", "smartDisableAccessibility setStateLocked is invoked, flag = %d", Integer.valueOf(i16));
            ((rd5.t0) rd5.t0.f344539d).g(new a(accessibilityManager));
        } catch (Throwable th6) {
            m2.s("AccessibilityUtil", "disableAccessibility exception -> " + th6.getMessage(), null);
        }
    }
}
