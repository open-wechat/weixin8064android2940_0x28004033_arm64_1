package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f84551d = new i3();

    public i3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").putBoolean("ENABLE_EMBED_HALF_SCREEN_EXPAND", zH);
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
