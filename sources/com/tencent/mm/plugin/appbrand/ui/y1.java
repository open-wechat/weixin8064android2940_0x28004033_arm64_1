package com.tencent.mm.plugin.appbrand.ui;

import android.preference.Preference;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes8.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f85113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(AppBrandDebugUI appBrandDebugUI) {
        super(1);
        this.f85113d = appBrandDebugUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        AppBrandDebugUI appBrandDebugUI = this.f85113d;
        if (zH) {
            Boolean bool = s7.f84977a;
            com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
            if (r4VarA != null) {
                r4VarA.S(new String[]{"enable_single_task_dispatch", "enable_three_proc_tasks_dispatch", "pref_key_run_in_mm_strategy_mmkv_config"});
            }
            AppBrandDebugUI.L6(appBrandDebugUI, it, true);
            Preference preferenceC = appBrandDebugUI.A.c("pref_key_enable_single_task_dispatch");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC : null, false);
            Preference preferenceC2 = appBrandDebugUI.A.c("pref_key_enable_three_proc_tasks_dispatch");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC2 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC2 : null, false);
            Preference preferenceC3 = appBrandDebugUI.A.c("pref_key_appbrand_runtime_run_in_mm_process");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC3 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC3 : null, false);
        } else {
            AppBrandDebugUI.L6(appBrandDebugUI, it, false);
        }
        return oh5.f0.f319900a;
    }
}
