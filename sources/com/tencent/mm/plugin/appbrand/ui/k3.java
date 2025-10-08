package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k3 f84595d = new k3();

    public k3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zH = it.h();
        oh5.g gVar = d4.f84428a;
        com.tencent.mm.sdk.platformtools.r4.H("AppBrandDebugUI").putBoolean("FORCE_AUTO_CLEAN_TASK_AND_DUMP", zH);
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
