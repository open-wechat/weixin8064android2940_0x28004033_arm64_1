package com.tencent.mm.plugin.appbrand.debugger.console;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f73263d = new m0();

    public m0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.app.z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        String str2 = a3.f181961b;
        kotlin.jvm.internal.o.f(str2, "getApplicationId(...)");
        String strI0 = wk5.n0.i0(str, str2, str);
        return strI0.length() == 0 ? FlattProperty.PROC_MM : strI0;
    }
}
