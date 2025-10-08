package l7;

/* loaded from: classes11.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f296313d;

    public p(q qVar, o oVar) {
        this.f296313d = qVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        r3 = r3 + r6;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r9 = this;
            l7.q r0 = r9.f296313d
            r0.getClass()
            r1 = -1
            r3 = 0
            l7.a r5 = r0.f296315b     // Catch: java.lang.Throwable -> L67
            m7.b r5 = (m7.b) r5     // Catch: java.lang.Throwable -> L67
            long r3 = r5.b()     // Catch: java.lang.Throwable -> L67
            l7.t r5 = r0.f296314a     // Catch: java.lang.Throwable -> L67
            l7.l r5 = (l7.l) r5     // Catch: java.lang.Throwable -> L67
            r5.d(r3)     // Catch: java.lang.Throwable -> L67
            l7.t r5 = r0.f296314a     // Catch: java.lang.Throwable -> L67
            l7.l r5 = (l7.l) r5     // Catch: java.lang.Throwable -> L67
            long r1 = r5.c()     // Catch: java.lang.Throwable -> L67
            r5 = 8192(0x2000, float:1.148E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L67
        L24:
            l7.t r6 = r0.f296314a     // Catch: java.lang.Throwable -> L67
            l7.l r6 = (l7.l) r6     // Catch: java.lang.Throwable -> L67
            int r6 = r6.f(r5)     // Catch: java.lang.Throwable -> L67
            r7 = -1
            if (r6 == r7) goto L5a
            java.lang.Object r7 = r0.f296317d     // Catch: java.lang.Throwable -> L67
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L67
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L43
            boolean r8 = r8.isInterrupted()     // Catch: java.lang.Throwable -> L43
            if (r8 != 0) goto L45
            boolean r8 = r0.f296320g     // Catch: java.lang.Throwable -> L43
            if (r8 == 0) goto L41
            goto L45
        L41:
            r8 = 0
            goto L46
        L43:
            r5 = move-exception
            goto L58
        L45:
            r8 = 1
        L46:
            if (r8 == 0) goto L4a
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L43
            goto L6f
        L4a:
            l7.a r8 = r0.f296315b     // Catch: java.lang.Throwable -> L43
            m7.b r8 = (m7.b) r8     // Catch: java.lang.Throwable -> L43
            r8.a(r5, r6)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L43
            long r6 = (long) r6
            long r3 = r3 + r6
            r0.b(r3, r1)     // Catch: java.lang.Throwable -> L67
            goto L24
        L58:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L43
            throw r5     // Catch: java.lang.Throwable -> L67
        L5a:
            r0.e()     // Catch: java.lang.Throwable -> L67
            r5 = 100
            r0.f296321h = r5     // Catch: java.lang.Throwable -> L67
            int r5 = r0.f296321h     // Catch: java.lang.Throwable -> L67
            r0.c(r5)     // Catch: java.lang.Throwable -> L67
            goto L6f
        L67:
            r5 = move-exception
            java.util.concurrent.atomic.AtomicInteger r6 = r0.f296318e     // Catch: java.lang.Throwable -> L76
            r6.incrementAndGet()     // Catch: java.lang.Throwable -> L76
            boolean r5 = r5 instanceof l7.n     // Catch: java.lang.Throwable -> L76
        L6f:
            r0.a()
            r0.b(r3, r1)
            return
        L76:
            r5 = move-exception
            r0.a()
            r0.b(r3, r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.p.run():void");
    }
}
