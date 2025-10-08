package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f71663d;

    public y(z zVar) {
        this.f71663d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f71663d;
        long j16 = zVar.f71683f;
        if (j16 > 0) {
            long j17 = zVar.f71684g;
            if (j17 > 0 && j17 <= j16) {
                di5.p pVar = zVar.f71682e;
                if (pVar == null) {
                    return;
                }
                pVar.invoke(Long.valueOf(j17), Long.valueOf(zVar.f71683f));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChromiumCronetDownloadCallback", "notifyProgressChange invalid bodyLength=" + zVar.f71683f + " currentWriteByte=" + zVar.f71684g, null);
    }
}
