package ds1;

/* loaded from: classes4.dex */
public final class e implements nu4.b {

    /* renamed from: d */
    public static final e f215736d = new e();

    /* JADX WARN: Removed duplicated region for block: B:46:0x003a  */
    @Override // nu4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(nu4.c r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = rg0.j1.a()
            if (r4 == 0) goto L6a
            ds1.b r4 = ds1.b.f215729d
            kotlin.jvm.internal.o.d(r5)
            boolean r5 = r5.booleanValue()
            monitor-enter(r4)
            r0 = 0
            if (r5 == 0) goto L3a
            java.util.concurrent.Future r1 = ds1.b.f215731f     // Catch: java.lang.Throwable -> L38
            if (r1 != 0) goto L3a
            java.lang.String r5 = "MicroMsg.DBLeafBackup"
            java.lang.String r1 = "Enqueue DB leaf backup."
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)     // Catch: java.lang.Throwable -> L38
            com.tencent.wcdb.support.CancellationSignal r5 = new com.tencent.wcdb.support.CancellationSignal     // Catch: java.lang.Throwable -> L38
            r5.<init>()     // Catch: java.lang.Throwable -> L38
            ds1.b.f215730e = r5     // Catch: java.lang.Throwable -> L38
            rd5.u0 r5 = rd5.t0.f344539d     // Catch: java.lang.Throwable -> L38
            rd5.t0 r5 = (rd5.t0) r5     // Catch: java.lang.Throwable -> L38
            r5.getClass()     // Catch: java.lang.Throwable -> L38
            r1 = 300000(0x493e0, double:1.482197E-318)
            de5.c r5 = r5.w(r4, r1, r0)     // Catch: java.lang.Throwable -> L38
            ds1.b.f215731f = r5     // Catch: java.lang.Throwable -> L38
            goto L69
        L38:
            r5 = move-exception
            goto L67
        L3a:
            if (r5 != 0) goto L69
            java.util.concurrent.Future r5 = ds1.b.f215731f     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L69
            java.lang.String r5 = "MicroMsg.DBLeafBackup"
            java.lang.String r1 = "Cancel DB leaf backup."
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)     // Catch: java.lang.Throwable -> L38
            com.tencent.wcdb.support.CancellationSignal r5 = ds1.b.f215730e     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L4e
            r5.cancel()     // Catch: java.lang.Throwable -> L38
        L4e:
            boolean r5 = ds1.b.f215732g     // Catch: java.lang.Throwable -> L38
            if (r5 != 0) goto L5f
            java.util.concurrent.Future r5 = ds1.b.f215731f     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L5a
            r1 = 0
            r5.cancel(r1)     // Catch: java.lang.Throwable -> L38
        L5a:
            ds1.b.f215730e = r0     // Catch: java.lang.Throwable -> L38
            ds1.b.f215731f = r0     // Catch: java.lang.Throwable -> L38
            goto L69
        L5f:
            java.lang.String r5 = "MicroMsg.DBLeafBackup"
            java.lang.String r1 = "Test cancel, cancellation delayed."
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)     // Catch: java.lang.Throwable -> L38
            goto L69
        L67:
            monitor-exit(r4)
            throw r5
        L69:
            monitor-exit(r4)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.e.a(nu4.c, java.lang.Object):void");
    }
}
