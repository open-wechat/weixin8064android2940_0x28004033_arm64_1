package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;

/* loaded from: classes8.dex */
public final class t3 implements tw4.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f84995a;

    public t3(AppBrandDebugUI appBrandDebugUI) {
        this.f84995a = appBrandDebugUI;
    }

    @Override // tw4.a1
    public final boolean onFinish(CharSequence charSequence) {
        PluginAppBrand.getProcessSharedPrefs().edit().putLong("AppBrandDebugUI.PAGE_CONTAINER_NAVIGATION_PUSH_TIMEOUT", com.tencent.mm.sdk.platformtools.x8.U(charSequence.toString(), d4.d())).apply();
        int i16 = AppBrandDebugUI.F;
        AppBrandDebugUI appBrandDebugUI = this.f84995a;
        appBrandDebugUI.O6();
        kf5.g gVar = appBrandDebugUI.A;
        if (gVar == null) {
            return true;
        }
        gVar.notifyDataSetChanged();
        return true;
    }
}
