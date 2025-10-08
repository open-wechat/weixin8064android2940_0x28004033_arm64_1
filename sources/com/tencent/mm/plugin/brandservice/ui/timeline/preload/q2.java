package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f89050d;

    /* renamed from: e */
    public final /* synthetic */ int f89051e;

    /* renamed from: f */
    public final /* synthetic */ String f89052f;

    public q2(long j16, int i16, String str) {
        this.f89050d = j16;
        this.f89051e = i16;
        this.f89052f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = x2.f89100d;
        long j16 = this.f89050d;
        HashMap map2 = (HashMap) map.get(Long.valueOf(j16));
        if (map2 != null) {
            Long lValueOf = Long.valueOf(j16);
            int i16 = this.f89051e;
            Integer numValueOf = Integer.valueOf(i16);
            String str = this.f89052f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherCallbackManager", "addPrefetchResult session: %d, prefetchResult: %d, url: %s", lValueOf, numValueOf, str);
            sj1.d0 d0Var = (sj1.d0) map2.get(str);
            if (d0Var == null) {
                return;
            }
            d0Var.f356778b = i16;
        }
    }
}
