package com.tencent.mm.plugin.zero;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.k2;

/* loaded from: classes9.dex */
public class e1 implements sg0.t {
    public e1(n1 n1Var) {
    }

    @Override // sg0.t
    public void b() {
        tg0.a.a("onStartupDone", new Object[0]);
    }

    @Override // sg0.t
    public void g(boolean z16) {
        if (z16) {
            k2.a(com.tencent.mm.sdk.platformtools.i.a(), true);
            k2.b(com.tencent.mm.sdk.platformtools.i.a(), true);
        }
        m2.b();
    }
}
