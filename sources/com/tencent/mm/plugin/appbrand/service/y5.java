package com.tencent.mm.plugin.appbrand.service;

import vj.z6;

/* loaded from: classes8.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.a {
    public y5(b6 b6Var) {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        z6 z6Var = (z6) bv4.n0.c(z6.class);
        if (z6Var != null) {
            return z6Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaServiceDevToolsLogicImpl", "devToolsService#get, devToolsService is null", null);
        return null;
    }
}
