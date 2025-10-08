package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.jsruntime.f2;
import com.tencent.mm.plugin.appbrand.ui.s7;

/* loaded from: classes8.dex */
public abstract class t0 {
    public static final int a(LuggageServiceType luggageServiceType) {
        int iOrdinal = luggageServiceType.ordinal();
        if (iOrdinal == 0) {
            return Integer.MAX_VALUE;
        }
        if (iOrdinal == 1) {
            return v0.h();
        }
        if (iOrdinal == 2) {
            return 0;
        }
        throw new oh5.j();
    }

    public static final s0 b() {
        return s7.g() ? new w0() : s7.h() ? new x0() : s7.i() ? new b1() : f2.f79071a.a() ? new e1() : new o();
    }
}
