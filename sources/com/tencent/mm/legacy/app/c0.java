package com.tencent.mm.legacy.app;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class c0 implements Runnable {
    public c0(d0 d0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.WeChatSplashStartup", "MMKernel onStartupDone", null);
        no4.c.f313044d = true;
        ph5.h0.A(no4.c.f313042b, no4.a.f313039d);
        ph5.h0.A(no4.c.f313043c, no4.b.f313040d);
    }
}
