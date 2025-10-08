package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f89055d;

    /* renamed from: e */
    public final /* synthetic */ boolean f89056e;

    public r2(long j16, boolean z16) {
        this.f89055d = j16;
        this.f89056e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sj1.a0 a0Var;
        HashMap map = x2.f89098b;
        long j16 = this.f89055d;
        WeakReference weakReference = (WeakReference) map.remove(Long.valueOf(j16));
        if (weakReference != null && (a0Var = (sj1.a0) weakReference.get()) != null) {
            HashMap map2 = (HashMap) x2.f89100d.remove(Long.valueOf(j16));
            ArrayList arrayList = new ArrayList();
            if (map2 != null) {
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    sj1.d0 d0Var = (sj1.d0) ((Map.Entry) it.next()).getValue();
                    Long lValueOf = Long.valueOf(j16);
                    boolean z16 = this.f89056e;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherCallbackManager", "notifyCallback session: %d, timeout: %s, url: %s, result: %d", lValueOf, Boolean.valueOf(z16), d0Var.f356777a.f356750a, Integer.valueOf(d0Var.f356778b));
                    if (z16 || d0Var.f356778b == 1) {
                        d0Var.f356778b = 8;
                        arrayList.add(d0Var);
                    } else {
                        arrayList.add(d0Var);
                    }
                }
            }
            a0Var.a(arrayList);
        }
        x2 x2Var = x2.f89097a;
        x2.f89099c.remove(Long.valueOf(j16));
        x2.f89100d.remove(Long.valueOf(j16));
    }
}
