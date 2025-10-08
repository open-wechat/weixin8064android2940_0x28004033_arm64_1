package com.tencent.mm.app;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final /* synthetic */ class q3$$p0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        final g4 g4Var = new g4();
        try {
            x3.f51253a.submit(new Runnable() { // from class: com.tencent.mm.app.q3$$y0
                @Override // java.lang.Runnable
                public final void run() {
                    int iB = com.tencent.mm.plugin.performance.watchdogs.a1.b();
                    g4 g4Var2 = g4Var;
                    g4Var2.f50795a = iB;
                    if (iB >= 130) {
                        g4Var2.f50796b = String.valueOf(com.tencent.mm.plugin.performance.watchdogs.a1.c());
                    } else {
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                        g4Var2.f50796b = null;
                    }
                }
            }).get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            g4Var.f50796b = "[time-out]";
        }
        return g4Var;
    }
}
