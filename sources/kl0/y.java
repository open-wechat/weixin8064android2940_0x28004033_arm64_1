package kl0;

/* loaded from: classes10.dex */
public abstract class y {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(android.content.Context r9) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r9 = "MicroMsg.JniHookHandler"
            java.lang.String r0 = "#init"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r1)
            boolean r9 = com.tencent.matrix.hook.jnihook.JniHookJni.f34053a
            r0 = 0
            r2 = 1
            if (r9 != 0) goto L4b
            com.tencent.matrix.hook.jnihook.JniHookJni r9 = com.tencent.matrix.hook.jnihook.JniHookJni.f34057e
            monitor-enter(r9)
            boolean r3 = com.tencent.matrix.hook.jnihook.JniHookJni.f34053a     // Catch: java.lang.Throwable -> L48
            if (r3 != 0) goto L46
            android.os.Looper r3 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L48
            android.os.Looper r4 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L48
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)     // Catch: java.lang.Throwable -> L48
            r3 = r3 ^ r2
            if (r3 != 0) goto L3e
            java.lang.String r3 = "matrix-jnihook"
            eo.d0.n(r3)     // Catch: java.lang.Throwable -> L31
            com.tencent.matrix.hook.jnihook.JniHookJni.f34053a = r2     // Catch: java.lang.Throwable -> L31
            goto L46
        L31:
            r3 = move-exception
            java.lang.String r4 = "Matrix.JniHookJni"
            java.lang.String r5 = "init err"
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L48
            vi.j.d(r4, r3, r5, r6)     // Catch: java.lang.Throwable -> L48
            com.tencent.matrix.hook.jnihook.JniHookJni.f34053a = r0     // Catch: java.lang.Throwable -> L48
            goto L46
        L3e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L48
            java.lang.String r1 = "Should init within main thread!"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L48
            throw r0     // Catch: java.lang.Throwable -> L48
        L46:
            monitor-exit(r9)
            goto L4b
        L48:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        L4b:
            boolean r9 = com.tencent.matrix.hook.jnihook.JniHookJni.f(r0, r2, r1)
            if (r9 == 0) goto L65
            com.tencent.matrix.hook.jnihook.JniHookJni.c()
            boolean r9 = com.tencent.matrix.hook.jnihook.JniHookJni.setHiddenApiExemptionsEnabled()
            if (r9 == 0) goto L65
            boolean r9 = nl.o.b()
            if (r9 == 0) goto L65
            kl0.x r9 = kl0.x.f291301d
            com.tencent.matrix.hook.jnihook.JniHookJni.e(r9)
        L65:
            java.lang.Class<rn.e> r9 = rn.e.class
            bv4.m r9 = bv4.n0.c(r9)
            rn.e r9 = (rn.e) r9
            kl0.t r9 = (kl0.t) r9
            r9.getClass()
            boolean r3 = com.tencent.matrix.hook.jnihook.JniHookJni.f(r0, r2, r1)
            if (r3 == 0) goto L83
            com.tencent.matrix.hook.jnihook.JniHookJni.c()
            boolean r3 = com.tencent.matrix.hook.jnihook.JniHookJni.setHiddenApiExemptionsEnabled()
            if (r3 == 0) goto L83
            r3 = r2
            goto L84
        L83:
            r3 = r0
        L84:
            java.lang.String r4 = "MicroMsg.HiddenApiExemptUtils"
            if (r3 == 0) goto Lde
            java.lang.String r3 = "tryExemptHiddenApis of builtin"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r1)
            java.lang.String[] r3 = ga5.a.f236989b
            java.lang.String r5 = "dalvik.system.VMRuntime"
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r6 = "getRuntime"
            java.lang.Class[] r7 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> Lcb
            java.lang.reflect.Method r6 = r5.getDeclaredMethod(r6, r7)     // Catch: java.lang.Exception -> Lcb
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> Lcb
            java.lang.Object r6 = r6.invoke(r1, r7)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r7 = "setHiddenApiExemptions"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> Lcb
            java.lang.Class<java.lang.String[]> r8 = java.lang.String[].class
            r2[r0] = r8     // Catch: java.lang.Exception -> Lcb
            java.lang.reflect.Method r0 = r5.getDeclaredMethod(r7, r2)     // Catch: java.lang.Exception -> Lcb
            java.lang.Object[] r2 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> Lcb
            r0.invoke(r6, r2)     // Catch: java.lang.Exception -> Lcb
            oh5.g r9 = r9.f291291d     // Catch: java.lang.Exception -> Lcb
            oh5.n r9 = (oh5.n) r9     // Catch: java.lang.Exception -> Lcb
            java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> Lcb
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> Lcb
            ph5.h0.v(r9, r3)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r9 = "setApiDenylistExemptions done"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r1)     // Catch: java.lang.Exception -> Lcb
            goto Le4
        Lcb:
            r9 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "setApiDenylistExemptions err: "
            r0.<init>(r2)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r4, r9, r1)
            goto Le4
        Lde:
            java.lang.String r9 = "tryExemptHiddenApis of builtin, disabled"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r1)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kl0.y.a(android.content.Context):void");
    }
}
