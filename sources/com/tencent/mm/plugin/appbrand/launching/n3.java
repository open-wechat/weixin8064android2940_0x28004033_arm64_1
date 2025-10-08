package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.u20;

/* loaded from: classes8.dex */
public final class n3 implements y6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f79919a;

    /* renamed from: b, reason: collision with root package name */
    public final u20 f79920b;

    /* renamed from: c, reason: collision with root package name */
    public final String f79921c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f79922d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f79923e;

    /* renamed from: f, reason: collision with root package name */
    public int f79924f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f79925g;

    public n3(String session, Collection requestPkgInfoList, u20 cgiCommRequestSource, String str) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(requestPkgInfoList, "requestPkgInfoList");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        this.f79919a = session;
        this.f79920b = cgiCommRequestSource;
        this.f79921c = str;
        this.f79922d = new LinkedList(requestPkgInfoList);
        this.f79923e = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        r7.remove();
        r2.f79924f = r6;
        r2.f79923e.put(r3, new oh5.l(r4, r5));
        c();
     */
    @Override // com.tencent.mm.plugin.appbrand.launching.y6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(com.tencent.mm.plugin.appbrand.launching.x6 r3, di5.l r4, di5.q r5, int r6, wq4.u20 r7, java.lang.String r8) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.o.g(r3, r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.o.g(r4, r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = "onError"
            kotlin.jvm.internal.o.g(r5, r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = "cgiCommRequestSource"
            kotlin.jvm.internal.o.g(r7, r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r7 = r2.f79921c     // Catch: java.lang.Throwable -> L66
            r0 = 0
            r1 = 1
            if (r7 == 0) goto L24
            int r7 = r7.length()     // Catch: java.lang.Throwable -> L66
            if (r7 != 0) goto L22
            goto L24
        L22:
            r7 = r0
            goto L25
        L24:
            r7 = r1
        L25:
            if (r7 != 0) goto L37
            if (r8 == 0) goto L2f
            int r7 = r8.length()     // Catch: java.lang.Throwable -> L66
            if (r7 != 0) goto L30
        L2f:
            r0 = r1
        L30:
            if (r0 != 0) goto L37
            java.lang.String r7 = r2.f79921c     // Catch: java.lang.Throwable -> L66
            in5.a.a(r7, r8)     // Catch: java.lang.Throwable -> L66
        L37:
            java.util.LinkedList r7 = r2.f79922d     // Catch: java.lang.Throwable -> L66
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L66
        L3d:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Throwable -> L66
            if (r8 == 0) goto L64
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L66
            com.tencent.mm.plugin.appbrand.launching.m6 r8 = (com.tencent.mm.plugin.appbrand.launching.m6) r8     // Catch: java.lang.Throwable -> L66
            kotlin.jvm.internal.o.d(r8)     // Catch: java.lang.Throwable -> L66
            int r8 = r2.b(r8, r3)     // Catch: java.lang.Throwable -> L66
            if (r8 != 0) goto L3d
            r7.remove()     // Catch: java.lang.Throwable -> L66
            r2.f79924f = r6     // Catch: java.lang.Throwable -> L66
            java.util.HashMap r6 = r2.f79923e     // Catch: java.lang.Throwable -> L66
            oh5.l r7 = new oh5.l     // Catch: java.lang.Throwable -> L66
            r7.<init>(r4, r5)     // Catch: java.lang.Throwable -> L66
            r6.put(r3, r7)     // Catch: java.lang.Throwable -> L66
            r2.c()     // Catch: java.lang.Throwable -> L66
        L64:
            monitor-exit(r2)
            return
        L66:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.n3.a(com.tencent.mm.plugin.appbrand.launching.x6, di5.l, di5.q, int, wq4.u20, java.lang.String):void");
    }

    public final int b(m6 m6Var, x6 x6Var) {
        if (kotlin.jvm.internal.o.b(m6Var.f79900d, x6Var.f80500d)) {
            if (m6Var.f79902f == x6Var.f80502f) {
                if (m6Var.f79903g == x6Var.f80503g) {
                    String str = m6Var.f79901e;
                    String str2 = str == null ? "" : str;
                    String str3 = x6Var.f80501e;
                    if (kotlin.jvm.internal.o.b(str2, str3 != null ? str3 : "")) {
                        return 0;
                    }
                    if (kotlin.jvm.internal.o.b(ModulePkgInfo.MAIN_MODULE_NAME, str)) {
                        String str4 = x6Var.f80501e;
                        if (str4 == null || str4.length() == 0) {
                            return 0;
                        }
                    }
                    return 1;
                }
            }
        }
        return -1;
    }

    public final void c() {
        if (!this.f79922d.isEmpty()) {
            return;
        }
        HashMap map = this.f79923e;
        int size = map.size();
        String str = this.f79919a;
        if (size <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.BatchGetCodePkgExecutor", "session(" + str + ")fireAllRequestsIfNeed requestCallbacks.size <= 0", null);
            return;
        }
        if (this.f79925g) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.BatchGetCodePkgExecutor", "session(" + str + ")fireAllRequestsIfNeed cgi reentry!", null);
            return;
        }
        try {
            LinkedList linkedList = new LinkedList(map.keySet());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.BatchGetCodePkgExecutor", "session(" + str + ")fireAllRequestsIfNeed real call CgiRouter with requests(" + ph5.n0.e0(linkedList, ",", null, null, 0, null, null, 62, null) + ')', null);
            v5.f80390a.e(linkedList, new l3(this), new m3(this), this.f79924f, this.f79920b, this.f79921c);
        } finally {
            this.f79925g = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        r0.remove();
        c();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void d(com.tencent.mm.plugin.appbrand.launching.m6 r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.o.g(r3, r0)     // Catch: java.lang.Throwable -> L26
            java.util.LinkedList r0 = r2.f79922d     // Catch: java.lang.Throwable -> L26
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L26
        Lc:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L26
            com.tencent.mm.plugin.appbrand.launching.m6 r1 = (com.tencent.mm.plugin.appbrand.launching.m6) r1     // Catch: java.lang.Throwable -> L26
            int r1 = r1.compareTo(r3)     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto Lc
            r0.remove()     // Catch: java.lang.Throwable -> L26
            r2.c()     // Catch: java.lang.Throwable -> L26
        L24:
            monitor-exit(r2)
            return
        L26:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.n3.d(com.tencent.mm.plugin.appbrand.launching.m6):void");
    }
}
