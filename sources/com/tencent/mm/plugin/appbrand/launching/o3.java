package com.tencent.mm.plugin.appbrand.launching;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f79974a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f79975b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f79976c;

    public o3(String session, Collection requestPkgInfoList, di5.l onProgress) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(requestPkgInfoList, "requestPkgInfoList");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        this.f79974a = onProgress;
        this.f79975b = new LinkedList(requestPkgInfoList);
        this.f79976c = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r7 > 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        r11 = fi5.d.b((r5 / r7) * 100.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        r10 = new com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress(r11, r5, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.plugin.appbrand.launching.m6 r10, com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress r11) {
        /*
            r9 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "progress"
            kotlin.jvm.internal.o.g(r11, r0)
            java.util.LinkedList r0 = r9.f79975b
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L1b
            di5.l r10 = r9.f79974a
            r10.invoke(r11)
            return
        L1b:
            java.util.HashMap r0 = r9.f79976c
            monitor-enter(r0)
            java.util.HashMap r1 = r9.f79976c     // Catch: java.lang.Throwable -> L77
            r1.put(r10, r11)     // Catch: java.lang.Throwable -> L77
            java.util.HashMap r10 = r9.f79976c     // Catch: java.lang.Throwable -> L77
            java.util.Collection r10 = r10.values()     // Catch: java.lang.Throwable -> L77
            java.lang.String r11 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r10, r11)     // Catch: java.lang.Throwable -> L77
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> L77
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> L77
            r1 = 0
            r5 = r1
            r7 = r5
        L38:
            boolean r11 = r10.hasNext()     // Catch: java.lang.Throwable -> L77
            if (r11 == 0) goto L57
            java.lang.Object r11 = r10.next()     // Catch: java.lang.Throwable -> L77
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress r11 = (com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress) r11     // Catch: java.lang.Throwable -> L77
            if (r11 == 0) goto L55
            long r3 = r11.f71034e     // Catch: java.lang.Throwable -> L77
            long r3 = java.lang.Math.max(r3, r1)     // Catch: java.lang.Throwable -> L77
            long r5 = r5 + r3
            long r3 = r11.f71035f     // Catch: java.lang.Throwable -> L77
            long r3 = java.lang.Math.max(r3, r1)     // Catch: java.lang.Throwable -> L77
            long r7 = r7 + r3
            goto L38
        L55:
            r10 = 0
            goto L6e
        L57:
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress r10 = new com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress     // Catch: java.lang.Throwable -> L77
            int r11 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r11 > 0) goto L5f
            r11 = 0
            goto L69
        L5f:
            float r11 = (float) r5     // Catch: java.lang.Throwable -> L77
            float r1 = (float) r7     // Catch: java.lang.Throwable -> L77
            float r11 = r11 / r1
            r1 = 1120403456(0x42c80000, float:100.0)
            float r11 = r11 * r1
            int r11 = fi5.d.b(r11)     // Catch: java.lang.Throwable -> L77
        L69:
            r4 = r11
            r3 = r10
            r3.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> L77
        L6e:
            monitor-exit(r0)
            if (r10 == 0) goto L76
            di5.l r11 = r9.f79974a
            r11.invoke(r10)
        L76:
            return
        L77:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.o3.a(com.tencent.mm.plugin.appbrand.launching.m6, com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress):void");
    }
}
