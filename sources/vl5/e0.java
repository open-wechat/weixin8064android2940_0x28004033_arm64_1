package vl5;

import java.util.ArrayDeque;

/* loaded from: classes14.dex */
public final class e0 implements bm5.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final bm5.k f384462d = new bm5.k();

    /* renamed from: e, reason: collision with root package name */
    public final bm5.k f384463e = new bm5.k();

    /* renamed from: f, reason: collision with root package name */
    public final long f384464f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f384465g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f384466h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g0 f384467i;

    public e0(g0 g0Var, long j16) {
        this.f384467i = g0Var;
        this.f384464f = j16;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j16;
        synchronized (this.f384467i) {
            this.f384465g = true;
            bm5.k kVar = this.f384463e;
            j16 = kVar.f17066e;
            kVar.skip(j16);
            if (!((ArrayDeque) this.f384467i.f384479e).isEmpty()) {
                this.f384467i.getClass();
            }
            this.f384467i.notifyAll();
        }
        if (j16 > 0) {
            this.f384467i.f384478d.k(j16);
        }
        this.f384467i.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    @Override // bm5.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f0(bm5.k r13, long r14) throws vl5.n0 {
        /*
            r12 = this;
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 < 0) goto Lab
        L6:
            vl5.g0 r2 = r12.f384467i
            monitor-enter(r2)
            vl5.g0 r3 = r12.f384467i     // Catch: java.lang.Throwable -> La8
            vl5.f0 r3 = r3.f384483i     // Catch: java.lang.Throwable -> La8
            r3.i()     // Catch: java.lang.Throwable -> La8
            vl5.g0 r3 = r12.f384467i     // Catch: java.lang.Throwable -> L9f
            vl5.b r4 = r3.f384485k     // Catch: java.lang.Throwable -> L9f
            if (r4 == 0) goto L17
            goto L18
        L17:
            r4 = 0
        L18:
            boolean r5 = r12.f384465g     // Catch: java.lang.Throwable -> L9f
            if (r5 != 0) goto L97
            java.util.Deque r3 = r3.f384479e     // Catch: java.lang.Throwable -> L9f
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch: java.lang.Throwable -> L9f
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto L2b
            vl5.g0 r3 = r12.f384467i     // Catch: java.lang.Throwable -> L9f
            r3.getClass()     // Catch: java.lang.Throwable -> L9f
        L2b:
            bm5.k r3 = r12.f384463e     // Catch: java.lang.Throwable -> L9f
            long r5 = r3.f17066e     // Catch: java.lang.Throwable -> L9f
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r8 = -1
            if (r7 <= 0) goto L65
            long r14 = java.lang.Math.min(r14, r5)     // Catch: java.lang.Throwable -> L9f
            long r13 = r3.f0(r13, r14)     // Catch: java.lang.Throwable -> L9f
            vl5.g0 r15 = r12.f384467i     // Catch: java.lang.Throwable -> L9f
            long r5 = r15.f384475a     // Catch: java.lang.Throwable -> L9f
            long r5 = r5 + r13
            r15.f384475a = r5     // Catch: java.lang.Throwable -> L9f
            if (r4 != 0) goto L7a
            vl5.z r15 = r15.f384478d     // Catch: java.lang.Throwable -> L9f
            vl5.m0 r15 = r15.f384568x     // Catch: java.lang.Throwable -> L9f
            int r15 = r15.a()     // Catch: java.lang.Throwable -> L9f
            int r15 = r15 / 2
            long r10 = (long) r15     // Catch: java.lang.Throwable -> L9f
            int r15 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r15 < 0) goto L7a
            vl5.g0 r15 = r12.f384467i     // Catch: java.lang.Throwable -> L9f
            vl5.z r3 = r15.f384478d     // Catch: java.lang.Throwable -> L9f
            int r5 = r15.f384477c     // Catch: java.lang.Throwable -> L9f
            long r6 = r15.f384475a     // Catch: java.lang.Throwable -> L9f
            r3.t(r5, r6)     // Catch: java.lang.Throwable -> L9f
            vl5.g0 r15 = r12.f384467i     // Catch: java.lang.Throwable -> L9f
            r15.f384475a = r0     // Catch: java.lang.Throwable -> L9f
            goto L7a
        L65:
            boolean r3 = r12.f384466h     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto L79
            if (r4 != 0) goto L79
            vl5.g0 r3 = r12.f384467i     // Catch: java.lang.Throwable -> L9f
            r3.g()     // Catch: java.lang.Throwable -> L9f
            vl5.g0 r3 = r12.f384467i     // Catch: java.lang.Throwable -> La8
            vl5.f0 r3 = r3.f384483i     // Catch: java.lang.Throwable -> La8
            r3.m()     // Catch: java.lang.Throwable -> La8
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La8
            goto L6
        L79:
            r13 = r8
        L7a:
            vl5.g0 r15 = r12.f384467i     // Catch: java.lang.Throwable -> La8
            vl5.f0 r15 = r15.f384483i     // Catch: java.lang.Throwable -> La8
            r15.m()     // Catch: java.lang.Throwable -> La8
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La8
            int r15 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r15 == 0) goto L8e
            vl5.g0 r15 = r12.f384467i
            vl5.z r15 = r15.f384478d
            r15.k(r13)
            return r13
        L8e:
            if (r4 != 0) goto L91
            return r8
        L91:
            vl5.n0 r13 = new vl5.n0
            r13.<init>(r4)
            throw r13
        L97:
            java.io.IOException r13 = new java.io.IOException     // Catch: java.lang.Throwable -> L9f
            java.lang.String r14 = "stream closed"
            r13.<init>(r14)     // Catch: java.lang.Throwable -> L9f
            throw r13     // Catch: java.lang.Throwable -> L9f
        L9f:
            r13 = move-exception
            vl5.g0 r14 = r12.f384467i     // Catch: java.lang.Throwable -> La8
            vl5.f0 r14 = r14.f384483i     // Catch: java.lang.Throwable -> La8
            r14.m()     // Catch: java.lang.Throwable -> La8
            throw r13     // Catch: java.lang.Throwable -> La8
        La8:
            r13 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La8
            throw r13
        Lab:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "byteCount < 0: "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.e0.f0(bm5.k, long):long");
    }

    @Override // bm5.h0
    public bm5.j0 h() {
        return this.f384467i.f384483i;
    }
}
