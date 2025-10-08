package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes.dex */
public final class c0 extends b0 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.b0
    public String C(com.tencent.mm.plugin.appbrand.jsapi.l env) {
        kotlin.jvm.internal.o.g(env, "env");
        if (!(env instanceof com.tencent.mm.plugin.appbrand.service.c0)) {
            return "";
        }
        k6 k6VarI0 = ((com.tencent.mm.plugin.appbrand.service.c0) env).I0();
        String strQ = k6VarI0 != null ? k6VarI0.Q() : null;
        return strQ == null ? "" : strQ;
    }
}
