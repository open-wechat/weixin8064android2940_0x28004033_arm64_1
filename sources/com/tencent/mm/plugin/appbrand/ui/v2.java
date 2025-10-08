package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes6.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f85034d = new v2();

    public v2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        h21.s0.f258367a.putBoolean("ENABLE_ALL_APP_DEBUG", it.h());
        return oh5.f0.f319900a;
    }
}
