package com.tencent.mm.sdk.platformtools;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public class e8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f8 f182059d;

    public e8(f8 f8Var) {
        this.f182059d = f8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("task run manualFinish = ");
        f8 f8Var = this.f182059d;
        sb6.append(f8Var.f182082f);
        m2.j("MicroMsg.SDK.SyncTask", sb6.toString(), null);
        if (f8Var.f182082f) {
            f8Var.b();
        } else {
            f8Var.c(f8Var.b());
        }
        long j16 = f8Var.f182080d;
        boolean z16 = x8.f182599a;
        f8Var.f182081e = SystemClock.elapsedRealtime() - j16;
    }
}
