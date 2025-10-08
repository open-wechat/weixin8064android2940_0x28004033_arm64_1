package com.tencent.mm.plugin.appbrand.ui;

import android.preference.Preference;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes8.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(AppBrandDebugUI appBrandDebugUI) {
        super(1);
        this.f84387d = appBrandDebugUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.appbrand.launching.g5 g5Var = com.tencent.mm.plugin.appbrand.launching.g5.f79741a;
        PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("com.tencent.mm.plugin.appbrand.launching.isForcedOpenWxaAppForTypedDemo", it.h()).apply();
        if (it.h()) {
            com.tencent.mm.plugin.appbrand.debugger.a aVar = com.tencent.mm.plugin.appbrand.debugger.a.f73168a;
            aVar.getClass();
            com.tencent.mm.plugin.appbrand.debugger.a.f73171d.b(aVar, com.tencent.mm.plugin.appbrand.debugger.a.f73169b[1], Boolean.FALSE);
            AppBrandDebugUI appBrandDebugUI = this.f84387d;
            Preference preferenceC = appBrandDebugUI.A.c("pref_key_force_open_wxa_app_for_dev_demo");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC : null, false);
        }
        return oh5.f0.f319900a;
    }
}
