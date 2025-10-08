package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final /* synthetic */ class k4$$c implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        g4 g4Var = new g4();
        int iB = com.tencent.mm.plugin.performance.watchdogs.a1.b();
        g4Var.f50795a = iB;
        if (iB < 130) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            g4Var.f50796b = null;
        } else {
            g4Var.f50796b = String.valueOf(com.tencent.mm.plugin.performance.watchdogs.a1.c());
        }
        return g4Var;
    }
}
