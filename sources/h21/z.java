package h21;

/* loaded from: classes.dex */
public final class z extends com.tencent.mm.sdk.event.n {
    public z() {
        super(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGlobalSystemConfigResUpdateListener", "<init>", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r15) throws java.lang.Throwable {
        /*
            r14 = this;
            com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent r15 = (com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent) r15
            dl.s2 r0 = r15.f51400g
            int r0 = r0.f214046a
            r1 = 0
            r2 = 38
            if (r0 != r2) goto La9
            java.lang.String r0 = "MicroMsg.AppBrandGlobalSystemConfigResUpdateListener"
            java.lang.String r3 = "callback called"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r4)
            dl.s2 r15 = r15.f51400g
            int r0 = r15.f214047b
            int r3 = r15.f214049d
            java.lang.String r7 = r15.f214048c
            boolean r15 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            r11 = 1
            if (r15 == 0) goto L3d
            boolean r15 = com.tencent.mm.vfs.w6.k(r7)
            if (r15 != 0) goto L3d
            java.lang.String r15 = "MicroMsg.AppBrandGlobalSystemConfigResUpdateListener"
            java.lang.String r1 = "handleResUpdate(%dv%d) resPath(%s) not exists"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r7}
            com.tencent.mm.sdk.platformtools.m2.e(r15, r1, r0)
            goto La8
        L3d:
            java.lang.String r15 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.a()
            boolean r5 = com.tencent.mm.vfs.w6.k(r15)
            if (r5 != 0) goto L4a
            java.lang.String r5 = "!fileExists"
            goto L60
        L4a:
            java.lang.String r5 = com.tencent.mm.vfs.w6.q(r7)
            java.lang.String r6 = com.tencent.mm.vfs.w6.q(r15)
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r8 != 0) goto L63
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L63
            java.lang.String r5 = "md5 updated"
        L60:
            r9 = r5
            r5 = r11
            goto L67
        L63:
            java.lang.String r5 = "md5 latested"
            r9 = r5
            r5 = r1
        L67:
            if (r5 == 0) goto L70
            boolean r15 = com.tencent.mm.sdk.platformtools.k1.d(r7, r15)
            if (r15 == 0) goto L70
            r1 = r11
        L70:
            java.lang.String r15 = "MicroMsg.AppBrandGlobalSystemConfigResUpdateListener"
            java.lang.String r12 = "handleResUpdate(%dv%d) resPath(%s) doCopy?:%b, reason:%s, copyOK?:%b"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            r5 = r6
            r6 = r8
            r8 = r10
            r10 = r13
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6, r7, r8, r9, r10}
            com.tencent.mm.sdk.platformtools.m2.j(r15, r12, r5)
            if (r1 == 0) goto La8
            java.lang.Class<com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig> r15 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.class
            monitor-enter(r15)
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.f72777r1 = r4     // Catch: java.lang.Throwable -> La5
            monitor-exit(r15)
            java.lang.Class<rw.r> r15 = rw.r.class
            bv4.m r15 = bv4.n0.c(r15)
            rw.r r15 = (rw.r) r15
            qw.a r15 = (qw.a) r15
            r15.sa(r2, r0, r3)
            goto La8
        La5:
            r0 = move-exception
            monitor-exit(r15)
            throw r0
        La8:
            r1 = r11
        La9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h21.z.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
