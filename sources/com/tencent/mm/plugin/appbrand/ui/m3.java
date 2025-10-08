package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m3 f84629d = new m3();

    public m3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").putBoolean("CLEAN_COMM_LIB_ON_WECHAT_COLD_LAUNCH", zH);
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
