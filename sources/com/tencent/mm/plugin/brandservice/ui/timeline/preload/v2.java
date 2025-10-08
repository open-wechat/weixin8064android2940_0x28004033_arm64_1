package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f89086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f89087e;

    public v2(long j16, List list) {
        this.f89086d = j16;
        this.f89087e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = x2.f89099c;
        long j16 = this.f89086d;
        if (map.containsKey(Long.valueOf(j16))) {
            HashMap map2 = x2.f89100d;
            if (!map2.containsKey(Long.valueOf(j16))) {
                map2.put(Long.valueOf(j16), new HashMap());
            }
            for (sj1.d0 d0Var : this.f89087e) {
                sj1.b0 b0Var = d0Var.f356777a;
                if (b0Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherCallbackManager", "setPreAuthResult session: %d, %d, url: %s", Long.valueOf(j16), Integer.valueOf(d0Var.f356778b), b0Var.f356750a);
                    HashMap map3 = (HashMap) x2.f89100d.get(Long.valueOf(j16));
                    if (map3 != null) {
                    }
                }
            }
        }
    }
}
