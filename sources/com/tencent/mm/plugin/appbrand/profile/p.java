package com.tencent.mm.plugin.appbrand.profile;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import vj.z6;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {
    public p(v vVar) {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        z6 z6Var = (z6) n0.c(z6.class);
        if (z6Var != null) {
            return z6Var;
        }
        m2.e("MicroMsg.LuggageProfileManagerWC", "devToolsService#get, devToolsService is null", null);
        return null;
    }
}
