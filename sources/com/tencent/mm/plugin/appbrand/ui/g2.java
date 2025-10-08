package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes6.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g2 f84502d = new g2();

    public g2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = !it.h();
        com.tencent.mm.plugin.appbrand.task.preload.w wVar = com.tencent.mm.plugin.appbrand.task.preload.x.f83949a;
        com.tencent.mm.sdk.platformtools.r4.H("__appbrand__preload__interval__limiter__").putBoolean("__key_test_disable__", z16);
        return oh5.f0.f319900a;
    }
}
