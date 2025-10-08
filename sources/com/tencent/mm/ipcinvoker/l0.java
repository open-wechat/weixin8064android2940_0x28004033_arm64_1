package com.tencent.mm.ipcinvoker;

/* loaded from: classes11.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f64366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f64367e;

    public l0(m0 m0Var, Runnable runnable) {
        this.f64367e = m0Var;
        this.f64366d = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r6 = this;
            ze0.a r0 = new ze0.a
            java.lang.Class<android.os.Looper> r1 = android.os.Looper.class
            java.lang.String r2 = "sThreadLocal"
            r0.<init>(r1, r2)
            monitor-enter(r0)
            r1 = 1
            java.lang.Object r1 = r0.a(r1)     // Catch: java.lang.Throwable -> L10 java.lang.IllegalArgumentException -> L12 java.lang.IllegalAccessException -> L1f java.lang.NoSuchFieldException -> L2c
            goto L39
        L10:
            r1 = move-exception
            goto L72
        L12:
            r1 = move-exception
            java.lang.String r2 = "SDK.ReflectStaticFieldSmith"
            java.lang.String r3 = "getWithoutThrow, exception occur :%s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L10
            af0.c.b(r2, r3, r1)     // Catch: java.lang.Throwable -> L10
            goto L38
        L1f:
            r1 = move-exception
            java.lang.String r2 = "SDK.ReflectStaticFieldSmith"
            java.lang.String r3 = "getWithoutThrow, exception occur :%s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L10
            af0.c.b(r2, r3, r1)     // Catch: java.lang.Throwable -> L10
            goto L38
        L2c:
            r1 = move-exception
            java.lang.String r2 = "SDK.ReflectStaticFieldSmith"
            java.lang.String r3 = "getWithoutThrow, exception occur :%s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L10
            af0.c.b(r2, r3, r1)     // Catch: java.lang.Throwable -> L10
        L38:
            r1 = 0
        L39:
            monitor-exit(r0)
            java.lang.ThreadLocal r1 = (java.lang.ThreadLocal) r1
            r0 = 3
            if (r1 == 0) goto L5f
            java.lang.Object r2 = r1.get()
            if (r2 != 0) goto L5f
            java.lang.String r2 = "IPC.ExecutorServiceCreatorImpl"
            java.lang.String r3 = "create a new Looper ThreadLocal variable."
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            bf0.a r5 = af0.c.f2836a
            r5.a(r0, r2, r3, r4)
            com.tencent.mm.ipcinvoker.m0 r0 = r6.f64367e
            com.tencent.mm.ipcinvoker.q0 r0 = r0.f64373e
            android.os.HandlerThread r0 = r0.f64394a
            android.os.Looper r0 = r0.getLooper()
            r1.set(r0)
            goto L6c
        L5f:
            java.lang.String r2 = "IPC.ExecutorServiceCreatorImpl"
            java.lang.String r3 = "ThreadLocal Looper variable is null or has set.(%s)"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            bf0.a r4 = af0.c.f2836a
            r4.a(r0, r2, r3, r1)
        L6c:
            java.lang.Runnable r0 = r6.f64366d
            r0.run()
            return
        L72:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ipcinvoker.l0.run():void");
    }
}
