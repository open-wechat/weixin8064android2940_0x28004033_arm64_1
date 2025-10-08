package com.tencent.mm.feature.performance;

/* loaded from: classes11.dex */
public final /* synthetic */ class c2$$e implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        int iG;
        int iO = dh.m.o();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        try {
            iG = dh.n1.j(com.tencent.mm.sdk.platformtools.a3.f181960a).g();
        } catch (Throwable unused) {
            iG = -1;
        }
        if (iO == iAvailableProcessors && (iG == -1 || iG == iAvailableProcessors)) {
            return;
        }
        zn.a.a(1, "CpuCoreNum", null, null, String.valueOf(iO), String.valueOf(iAvailableProcessors), String.valueOf(iG));
    }
}
