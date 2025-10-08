package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;

/* loaded from: classes8.dex */
public class v implements o0.a {
    public v(w wVar) {
    }

    @Override // o0.a
    public Object apply(Object obj) {
        b5 b5Var = (b5) obj;
        if (b5Var == null) {
            return null;
        }
        try {
            if (b5Var.D0().b()) {
                ((h4) bv4.n0.c(h4.class)).p7(r5.f83597u);
            } else if (b5Var.D0().c()) {
                ((h4) bv4.n0.c(h4.class)).ze(r5.f83597u);
            } else {
                ((h4) bv4.n0.c(h4.class)).ng(r5.f83597u);
            }
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.WXBizLogic", e16, "prefetchWxaAttrs-preloadEnv", new Object[0]);
            return null;
        }
    }
}
