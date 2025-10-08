package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f85100d = new x2();

    public x2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("AppBrandDebugUI.SHOW_DEBUG_HINT_FOR_WXA_APP_LAUNCH_PROCESS", zH).apply();
        return oh5.f0.f319900a;
    }
}
