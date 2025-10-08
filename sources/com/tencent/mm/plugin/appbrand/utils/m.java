package com.tencent.mm.plugin.appbrand.utils;

import android.system.ErrnoException;

/* loaded from: classes8.dex */
public class m implements Runnable, a5 {

    /* renamed from: d */
    public final Runnable f85257d;

    /* renamed from: e */
    public final String f85258e;

    public m(Runnable runnable) {
        this.f85257d = runnable;
        this.f85258e = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f85257d.run();
        } catch (Throwable th6) {
            if (th6 instanceof ErrnoException) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AccountScopedRunnable", th6, "caught exception inside AccountScopedRunnable", new Object[0]);
            if (rg0.j1.b().f345558p && rg0.j1.a()) {
                throw th6;
            }
        }
    }

    public m(Runnable runnable, String str) {
        this.f85257d = runnable;
        this.f85258e = str;
    }
}
