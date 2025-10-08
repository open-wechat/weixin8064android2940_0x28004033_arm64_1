package com.tencent.mm.pluginsdk.res.downloader.model;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final Map f179392a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f179393b = new ConcurrentHashMap();

    public final void a(String str) {
        Future future = (Future) ((ConcurrentHashMap) this.f179393b).remove(str);
        if (future != null) {
            future.cancel(true);
        }
        ((ConcurrentHashMap) this.f179392a).remove(str);
    }

    public final void b() {
        Map map = this.f179393b;
        Iterator it = ((ConcurrentHashMap) map).keySet().iterator();
        while (it.hasNext()) {
            Future future = (Future) ((ConcurrentHashMap) map).get((String) it.next());
            if (future != null) {
                future.cancel(true);
            }
        }
        ((ConcurrentHashMap) this.f179392a).clear();
        ((ConcurrentHashMap) map).clear();
    }

    public abstract rd5.f c();

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean d(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map r0 = r1.f179393b     // Catch: java.lang.Throwable -> L1b
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L18
            java.util.Map r0 = r1.f179392a     // Catch: java.lang.Throwable -> L1b
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L1b
            boolean r2 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L16
            goto L18
        L16:
            r2 = 0
            goto L19
        L18:
            r2 = 1
        L19:
            monitor-exit(r1)
            return r2
        L1b:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.n.d(java.lang.String):boolean");
    }

    public abstract m e(k kVar);

    public final void f(k kVar) {
        ((ConcurrentHashMap) this.f179392a).put(kVar.a(), kVar);
        c().submit(e(kVar));
    }
}
