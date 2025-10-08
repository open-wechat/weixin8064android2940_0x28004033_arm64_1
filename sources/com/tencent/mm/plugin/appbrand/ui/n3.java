package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n3 f84646d = new n3();

    public n3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").putBoolean("ENABLE_COMM_LIB_DOWNLOAD_PKG_WEAKNET_MOCK", zH);
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
