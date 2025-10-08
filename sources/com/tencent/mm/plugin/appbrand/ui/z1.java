package com.tencent.mm.plugin.appbrand.ui;

import android.preference.Preference;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes8.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f85132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(AppBrandDebugUI appBrandDebugUI) {
        super(1);
        this.f85132d = appBrandDebugUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        AppBrandDebugUI appBrandDebugUI = this.f85132d;
        if (zH) {
            s7.e(false);
            s7.f(false);
            s7.c(false);
            s7.d(true);
            AppBrandDebugUI.L6(appBrandDebugUI, it, true);
            Preference preferenceC = appBrandDebugUI.A.c("pref_key_enable_single_task_dispatch");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC : null, false);
            Preference preferenceC2 = appBrandDebugUI.A.c("pref_key_enable_three_proc_tasks_dispatch");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC2 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC2 : null, false);
            Preference preferenceC3 = appBrandDebugUI.A.c("pref_key_enable_legacy_tasks_dispatch");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC3 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC3 : null, false);
            Preference preferenceC4 = appBrandDebugUI.A.c("pref_key_appbrand_runtime_fallback_to_run_in_mm_process_if_no_appbrand_process");
            AppBrandDebugUI.L6(appBrandDebugUI, preferenceC4 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceC4 : null, false);
        } else {
            AppBrandDebugUI.L6(appBrandDebugUI, it, false);
            s7.d(false);
        }
        return oh5.f0.f319900a;
    }
}
