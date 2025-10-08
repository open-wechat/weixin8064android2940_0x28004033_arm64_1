package com.tencent.mm.pluginsdk.res.downloader.model;

/* loaded from: classes8.dex */
public class b0 extends n {

    /* renamed from: c */
    public final rd5.f f179366c;

    /* renamed from: d */
    public final g f179367d;

    public b0(String str, g gVar) {
        this.f179366c = new j(this, str, 4, 4, new a0());
        this.f179367d = gVar;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.n
    public rd5.f c() {
        return this.f179366c;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int g(com.tencent.mm.pluginsdk.res.downloader.model.u r8) {
        /*
            r7 = this;
            java.lang.String r0 = r8.f179413a
            boolean r0 = r7.d(r0)
            r1 = 0
            java.lang.String r2 = "MicroMsg.ResDownloader.NetworkWorker"
            java.lang.String r3 = r8.f179413a
            if (r0 != 0) goto L7c
            java.util.Map r0 = r7.f179393b
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto L19
            goto L7c
        L19:
            int r0 = vn.p1.a()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r5 = r8.f179414b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r6}
            java.lang.String r6 = "currentNetType(%d), requestNetType(%d)"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
            r4 = 2
            r6 = 1
            if (r0 != 0) goto L35
            goto L3c
        L35:
            if (r4 != r5) goto L38
            goto L3a
        L38:
            if (r0 != r6) goto L3c
        L3a:
            r0 = r6
            goto L3d
        L3c:
            r0 = r1
        L3d:
            if (r0 != 0) goto L4a
            java.lang.Object[] r8 = new java.lang.Object[]{r3}
            java.lang.String r0 = "urlKey = %s, mismatch networkType , skip task"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r8)
            return r6
        L4a:
            rd5.f r0 = r7.f179366c
            boolean r2 = r0.isShutdown()
            if (r2 != 0) goto L73
            boolean r2 = r0.isTerminated()
            if (r2 != 0) goto L73
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f344498d
            int r0 = r0.get()
            if (r0 >= 0) goto L62
            r2 = r6
            goto L63
        L62:
            r2 = r1
        L63:
            if (r2 != 0) goto L70
            r2 = 1610612736(0x60000000, float:3.689349E19)
            if (r0 >= r2) goto L6b
            r0 = r6
            goto L6c
        L6b:
            r0 = r1
        L6c:
            if (r0 == 0) goto L70
            r0 = r6
            goto L71
        L70:
            r0 = r1
        L71:
            if (r0 == 0) goto L74
        L73:
            r1 = r6
        L74:
            if (r1 == 0) goto L78
            r8 = 4
            return r8
        L78:
            r7.f(r8)
            return r4
        L7c:
            java.lang.Object[] r8 = new java.lang.Object[]{r3}
            java.lang.String r0 = "urlKey = %s is already queueing, skip repeated task"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.b0.g(com.tencent.mm.pluginsdk.res.downloader.model.u):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        r0 = null;
     */
    @Override // com.tencent.mm.pluginsdk.res.downloader.model.n
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.pluginsdk.res.downloader.model.m e(com.tencent.mm.pluginsdk.res.downloader.model.u r8) {
        /*
            r7 = this;
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "request.class = "
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "MicroMsg.ResDownloader.NetworkWorker"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<rw.s> r0 = rw.s.class
            bv4.m r0 = bv4.n0.c(r0)
            rw.s r0 = (rw.s) r0
            qw.o r0 = (qw.o) r0
            r0.getClass()
            com.tencent.mm.pluginsdk.res.downloader.model.l0 r0 = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a
            r0.getClass()
            java.lang.String r0 = r8.c()
            int r0 = r0.hashCode()
            java.util.Collection r3 = com.tencent.mm.pluginsdk.res.downloader.model.m0.a()
            java.util.Iterator r3 = r3.iterator()
        L36:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L76
            java.lang.Object r4 = r3.next()
            com.tencent.mm.pluginsdk.res.downloader.model.o r4 = (com.tencent.mm.pluginsdk.res.downloader.model.o) r4
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r5 = "CheckResUpdate"
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            java.lang.String r5 = "MicroMsg.ResDownloaderCore"
            java.lang.String r6 = "plugin = %s, groupId = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            r4 = -1894509183(0xffffffff8f141581, float:-7.301105E-30)
            if (r4 != r0) goto L36
            boolean r0 = r8 instanceof com.tencent.mm.pluginsdk.res.downloader.checkresupdate.t
            java.lang.String r3 = "MicroMsg.ResDownloader.CheckResUpdateHelper"
            if (r0 != 0) goto L68
            java.lang.String r0 = "get mismatch NetworkRequest type, return null"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            goto L76
        L68:
            java.lang.String r0 = "return CheckResUpdateNetworkRequestHandler"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.u r0 = new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.u
            r3 = r8
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.t r3 = (com.tencent.mm.pluginsdk.res.downloader.checkresupdate.t) r3
            r0.<init>(r3)
            goto L77
        L76:
            r0 = r2
        L77:
            if (r0 != 0) goto L83
            java.lang.String r0 = "get null handler from plugin, use default handler"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            com.tencent.mm.pluginsdk.res.downloader.model.y r0 = new com.tencent.mm.pluginsdk.res.downloader.model.y
            r0.<init>(r8)
        L83:
            com.tencent.mm.pluginsdk.res.downloader.model.g r8 = r7.f179367d
            r0.f179437g = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.b0.e(com.tencent.mm.pluginsdk.res.downloader.model.u):com.tencent.mm.pluginsdk.res.downloader.model.m");
    }
}
