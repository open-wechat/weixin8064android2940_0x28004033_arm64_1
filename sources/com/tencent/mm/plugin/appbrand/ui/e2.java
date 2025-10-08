package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes8.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e2 f84444d = new e2();

    public e2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.appbrand.launching.g5 g5Var = com.tencent.mm.plugin.appbrand.launching.g5.f79741a;
        PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("com.tencent.mm.plugin.appbrand.launching.isForcedCloseDemoCheckForWarmLaunchWxaApp", it.h()).apply();
        return oh5.f0.f319900a;
    }
}
