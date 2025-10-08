package m71;

/* loaded from: classes15.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f302990d;

    public t(v vVar, s sVar) {
        this.f302990d = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d A[Catch: all -> 0x0052, TryCatch #0 {, blocks: (B:6:0x000b, B:8:0x0011, B:10:0x0013, B:12:0x001b, B:21:0x0031, B:23:0x0037, B:24:0x003f, B:26:0x0045, B:27:0x004d, B:28:0x0050), top: B:37:0x000b }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r6 = this;
            m71.v r0 = r6.f302990d
            m71.u r0 = r0.f302994d
            if (r0 == 0) goto L55
            o71.m r0 = (o71.m) r0
            o71.x r1 = r0.f317038a
            monitor-enter(r1)
            o71.x r2 = r0.f317038a     // Catch: java.lang.Throwable -> L52
            boolean r2 = r2.K     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L52
            goto L55
        L13:
            o71.x r2 = r0.f317038a     // Catch: java.lang.Throwable -> L52
            boolean r2 = r2.J()     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L50
            o71.x r2 = r0.f317038a     // Catch: java.lang.Throwable -> L52
            c8.i r3 = r2.f317049r     // Catch: java.lang.Throwable -> L52
            c8.k r3 = (c8.k) r3     // Catch: java.lang.Throwable -> L52
            int r3 = r3.f20535k     // Catch: java.lang.Throwable -> L52
            r4 = 1
            r5 = 0
            if (r3 == r4) goto L4d
            r4 = 2
            if (r3 == r4) goto L31
            r4 = 3
            if (r3 == r4) goto L31
            r0 = 4
            if (r3 == r0) goto L4d
            goto L50
        L31:
            boolean r3 = r2.J()     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L3f
            c8.i r2 = r2.f317049r     // Catch: java.lang.Throwable -> L52
            c8.k r2 = (c8.k) r2     // Catch: java.lang.Throwable -> L52
            int r5 = r2.g()     // Catch: java.lang.Throwable -> L52
        L3f:
            o71.x r2 = r0.f317038a     // Catch: java.lang.Throwable -> L52
            int r3 = r2.H     // Catch: java.lang.Throwable -> L52
            if (r5 == r3) goto L50
            r2.A(r5)     // Catch: java.lang.Throwable -> L52
            o71.x r0 = r0.f317038a     // Catch: java.lang.Throwable -> L52
            r0.H = r5     // Catch: java.lang.Throwable -> L52
            goto L50
        L4d:
            r2.S(r5)     // Catch: java.lang.Throwable -> L52
        L50:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L52
            goto L55
        L52:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L52
            throw r0
        L55:
            m71.v r0 = r6.f302990d
            boolean r0 = r0.f302991a
            if (r0 == 0) goto L67
            m71.v r0 = r6.f302990d
            android.os.Handler r1 = r0.f302993c
            m71.t r2 = r0.f302995e
            int r0 = r0.f302992b
            long r3 = (long) r0
            r1.postDelayed(r2, r3)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m71.t.run():void");
    }
}
