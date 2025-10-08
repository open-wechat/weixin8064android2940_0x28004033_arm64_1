package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g3 f84503d = new g3();

    public g3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("AppBrandDebugUI.WEAPP_ALL_CONTACT_TRANSPARENT_BACKGROUND_ENABLED", zH).apply();
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
