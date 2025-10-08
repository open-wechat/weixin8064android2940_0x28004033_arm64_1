package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes6.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j3 f84573d = new j3();

    public j3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.appbrand.debugger.a aVar = com.tencent.mm.plugin.appbrand.debugger.a.f73168a;
        boolean zH = it.h();
        aVar.getClass();
        com.tencent.mm.plugin.appbrand.debugger.a.f73170c.b(aVar, com.tencent.mm.plugin.appbrand.debugger.a.f73169b[0], Boolean.valueOf(zH));
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
