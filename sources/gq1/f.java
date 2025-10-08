package gq1;

/* loaded from: classes8.dex */
public class f implements dq1.f {
    @Override // dq1.f
    public boolean a(int i16) {
        return i16 < 26;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x004c  */
    @Override // dq1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r11 = this;
            java.lang.String r0 = "sService"
            java.lang.Class<co.a> r1 = co.a.class
            java.lang.String r2 = "MicroMsg.ToastBadTokenFix"
            r3 = 1
            r4 = 0
            r5 = 0
            java.lang.String r6 = "getService"
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            java.lang.reflect.Method r6 = r1.getDeclaredMethod(r6, r7)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            r6.setAccessible(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            r6.invoke(r5, r7)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            java.lang.reflect.Field r6 = r1.getDeclaredField(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            r6.setAccessible(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            java.lang.Object r6 = r6.get(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.NoSuchMethodException -> L2f java.lang.IllegalAccessException -> L38 java.lang.NoSuchFieldException -> L41
            goto L4a
        L26:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r5)
            goto L49
        L2f:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r5)
            goto L49
        L38:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r5)
            goto L49
        L41:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r5)
        L49:
            r6 = r5
        L4a:
            if (r6 == 0) goto Lbc
            java.lang.Object r7 = gq1.e.f255358a
            if (r7 != 0) goto L88
            java.lang.Class r7 = r6.getClass()     // Catch: java.lang.Exception -> L7e
            java.lang.ClassLoader r7 = r7.getClassLoader()     // Catch: java.lang.Exception -> L7e
            java.lang.Class r8 = r6.getClass()     // Catch: java.lang.Exception -> L7e
            java.lang.Class[] r8 = r8.getInterfaces()     // Catch: java.lang.Exception -> L7e
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L7e
            r10 = 25
            if (r9 != r10) goto L72
            gq1.c r9 = new gq1.c     // Catch: java.lang.Exception -> L7e
            r9.<init>(r6)     // Catch: java.lang.Exception -> L7e
            java.lang.Object r6 = java.lang.reflect.Proxy.newProxyInstance(r7, r8, r9)     // Catch: java.lang.Exception -> L7e
            gq1.e.f255358a = r6     // Catch: java.lang.Exception -> L7e
            goto L88
        L72:
            gq1.d r9 = new gq1.d     // Catch: java.lang.Exception -> L7e
            r9.<init>(r6)     // Catch: java.lang.Exception -> L7e
            java.lang.Object r6 = java.lang.reflect.Proxy.newProxyInstance(r7, r8, r9)     // Catch: java.lang.Exception -> L7e
            gq1.e.f255358a = r6     // Catch: java.lang.Exception -> L7e
            goto L88
        L7e:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            java.lang.String r7 = "MicroMsg.ProxyNotificationManager"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r6, r5)
        L88:
            java.lang.Object r6 = gq1.e.f255358a
            if (r6 != 0) goto L92
            java.lang.String r0 = "INotificationManagerInvocationHandler.getProxy null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r5)
            return r4
        L92:
            java.lang.String r7 = "INotificationManagerInvocationHandler.getProxy succ"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r5)
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.IllegalAccessException -> Lab java.lang.NoSuchFieldException -> Lb4
            r0.setAccessible(r3)     // Catch: java.lang.IllegalAccessException -> Lab java.lang.NoSuchFieldException -> Lb4
            bq1.a.a(r0)     // Catch: java.lang.IllegalAccessException -> Lab java.lang.NoSuchFieldException -> Lb4
            r0.set(r5, r6)     // Catch: java.lang.IllegalAccessException -> Lab java.lang.NoSuchFieldException -> Lb4
            java.lang.String r0 = "replace succ"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)     // Catch: java.lang.IllegalAccessException -> Lab java.lang.NoSuchFieldException -> Lb4
            return r3
        Lab:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r5)
            goto Lbc
        Lb4:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r5)
        Lbc:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gq1.f.b():boolean");
    }
}
