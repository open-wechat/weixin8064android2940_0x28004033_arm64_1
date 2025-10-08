package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h3 f84532d = new h3();

    public h3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.f204089d = d4.g() ? com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").getBoolean("ENABLE_EMBED_HALF_SCREEN_EXPAND", false) : false;
        it.i(8);
        return oh5.f0.f319900a;
    }
}
