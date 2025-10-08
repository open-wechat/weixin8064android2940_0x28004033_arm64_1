package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.weui.base.preference.CheckBoxPreference;

/* loaded from: classes6.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e3 f84445d = new e3();

    public e3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBoxPreference it = (CheckBoxPreference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.appbrand.service.b0 b0Var = com.tencent.mm.plugin.appbrand.service.b0.f83465a;
        b0Var.c(it.h());
        it.j(it.h());
        if (b0Var.b()) {
            com.tencent.mm.plugin.appbrand.utils.q3 q3Var = com.tencent.mm.plugin.appbrand.utils.q3.f85279a;
            ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.q3.f85280b).getValue()).putInt("MicroMsg.LuggageTraceBooter", -1);
        }
        return oh5.f0.f319900a;
    }
}
