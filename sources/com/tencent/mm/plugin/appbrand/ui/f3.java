package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes6.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f3 f84472d = new f3();

    public f3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.appbrand.service.b0 b0Var = com.tencent.mm.plugin.appbrand.service.b0.f83465a;
        boolean zH = it.h();
        b0Var.getClass();
        com.tencent.mm.plugin.appbrand.service.b0.f83468d.c(b0Var, com.tencent.mm.plugin.appbrand.service.b0.f83466b[1], Boolean.valueOf(zH));
        it.j(it.h());
        return oh5.f0.f319900a;
    }
}
