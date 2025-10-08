package com.tencent.mm.plugin.gif;

import android.os.SystemClock;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f133691d;

    public l(n nVar) {
        this.f133691d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        n nVar = this.f133691d;
        if (jUptimeMillis >= nVar.B) {
            nVar.invalidateSelf();
        }
    }
}
