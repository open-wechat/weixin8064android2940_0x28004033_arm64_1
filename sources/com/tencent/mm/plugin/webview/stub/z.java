package com.tencent.mm.plugin.webview.stub;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class z implements ru0.c {
    public z(a0 a0Var) {
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        m2.j("MicroMsg.WebViewStubService", "onGetLocation %b %f|%f", Boolean.valueOf(z16), Float.valueOf(f16), Float.valueOf(f17));
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        return false;
    }
}
