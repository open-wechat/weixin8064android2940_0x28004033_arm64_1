package lr1;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f299315d = new f();

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r0 == 0) goto Laf
            bs1.a r0 = lr1.g.f299319o
            int r0 = r0.size()
            if (r0 != 0) goto Laf
            boolean r0 = lr1.g.f299321q
            if (r0 != 0) goto Laf
            boolean r0 = lr1.g.f299322r
            if (r0 != 0) goto Laf
            lr1.g r0 = lr1.g.f299316i
            java.lang.String r1 = "<get-values>(...)"
            r2 = 0
            java.lang.String r3 = "android.app.ActivityThread"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Exception -> L94
            java.lang.String r4 = "currentActivityThread"
            r5 = 0
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L94
            java.lang.reflect.Method r4 = r3.getMethod(r4, r6)     // Catch: java.lang.Exception -> L94
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L94
            java.lang.Object r4 = r4.invoke(r2, r5)     // Catch: java.lang.Exception -> L94
            java.lang.String r5 = "mActivities"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r5)     // Catch: java.lang.Exception -> L94
            r5 = 1
            r3.setAccessible(r5)     // Catch: java.lang.Exception -> L94
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Exception -> L94
            java.lang.String r4 = "null cannot be cast to non-null type android.util.ArrayMap<*, *>"
            kotlin.jvm.internal.o.e(r3, r4)     // Catch: java.lang.Exception -> L94
            android.util.ArrayMap r3 = (android.util.ArrayMap) r3     // Catch: java.lang.Exception -> L94
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Exception -> L94
            r4 = r4 ^ r5
            if (r4 == 0) goto L94
            java.util.Collection r4 = r3.values()     // Catch: java.lang.Exception -> L94
            kotlin.jvm.internal.o.f(r4, r1)     // Catch: java.lang.Exception -> L94
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Exception -> L94
            r4 = r4 ^ r5
            if (r4 == 0) goto L94
            java.util.Collection r3 = r3.values()     // Catch: java.lang.Exception -> L94
            kotlin.jvm.internal.o.f(r3, r1)     // Catch: java.lang.Exception -> L94
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Exception -> L94
            java.util.List r1 = ph5.n0.v0(r3)     // Catch: java.lang.Exception -> L94
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L94
        L6b:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Exception -> L94
            if (r3 == 0) goto L94
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Exception -> L94
            java.lang.Class r4 = r3.getClass()     // Catch: java.lang.Exception -> L94
            java.lang.String r6 = "activity"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r6)     // Catch: java.lang.Exception -> L94
            r4.setAccessible(r5)     // Catch: java.lang.Exception -> L94
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L94
            java.lang.String r4 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r3, r4)     // Catch: java.lang.Exception -> L94
            android.app.Activity r3 = (android.app.Activity) r3     // Catch: java.lang.Exception -> L94
            boolean r4 = r0.t(r3)     // Catch: java.lang.Exception -> L94
            if (r4 != 0) goto L6b
            goto L95
        L94:
            r3 = r2
        L95:
            if (r3 == 0) goto Laf
            java.lang.Class r0 = r3.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "[startMonitor] mainProcess already start activity : "
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "Amoeba.AppEventMonitor"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            lr1.g r0 = lr1.g.f299316i
            r0.onActivityStarted(r3)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lr1.f.run():void");
    }
}
