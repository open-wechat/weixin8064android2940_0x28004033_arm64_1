package com.tencent.mm.plugin.appbrand.ui;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;

/* loaded from: classes8.dex */
public abstract class d4 {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f84428a = oh5.h.b(oh5.i.f319904e, c4.f84389d);

    public static final boolean a() {
        if (g()) {
            return com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").getBoolean("CLEAN_COMM_LIB_ON_WECHAT_COLD_LAUNCH", false);
        }
        return false;
    }

    public static final boolean b() {
        if (g()) {
            return com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").getBoolean("ENABLE_COMM_LIB_DOWNLOAD_PKG_WEAKNET_MOCK", false);
        }
        return false;
    }

    public static final boolean c() {
        if (g()) {
            return com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").getBoolean("FORCE_AUTO_CLEAN_TASK_AND_DUMP", false);
        }
        return false;
    }

    public static final long d() {
        if (g()) {
            return PluginAppBrand.getProcessSharedPrefs().getLong("AppBrandDebugUI.PAGE_CONTAINER_NAVIGATION_PUSH_TIMEOUT", 500L);
        }
        return 500L;
    }

    public static final boolean e() {
        if (!g()) {
            return false;
        }
        SharedPreferences processSharedPrefs = PluginAppBrand.getProcessSharedPrefs();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return processSharedPrefs.getBoolean("AppBrandDebugUI.SHOW_DEBUG_HINT_FOR_WXA_APP_LAUNCH_PROCESS", false);
    }

    public static final boolean f() {
        if (g()) {
            return PluginAppBrand.getProcessSharedPrefs().getBoolean("AppBrandDebugUI.WEAPP_ALL_CONTACT_TRANSPARENT_BACKGROUND_ENABLED", false);
        }
        return false;
    }

    public static final boolean g() {
        return ((Boolean) f84428a.getValue()).booleanValue();
    }
}
