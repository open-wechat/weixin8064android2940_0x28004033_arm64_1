package du4;

/* loaded from: classes6.dex */
public final class i extends c {
    @Override // du4.p
    public String a() {
        return "telephony.registry";
    }

    @Override // du4.p
    public String c() {
        return "com.android.internal.telephony.ITelephonyRegistry";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // du4.c, du4.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(java.lang.Object r8) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r7 = this;
            java.lang.String r0 = "TelephonyManager-sRegistry = "
            java.lang.String r1 = "service"
            kotlin.jvm.internal.o.g(r8, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 >= r2) goto L67
            java.lang.String r1 = "android.telephony.TelephonyManager"
            r2 = 0
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> L16
            goto L17
        L16:
            r1 = r2
        L17:
            java.lang.String r3 = "HookPhoneRegisterProcessor"
            if (r1 == 0) goto L26
            java.lang.String r4 = "sRegistry"
            java.lang.reflect.Field r4 = r1.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L23
            goto L27
        L23:
            r0 = move-exception
            r4 = r2
            goto L38
        L26:
            r4 = r2
        L27:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L37
            r5.append(r4)     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L37
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)     // Catch: java.lang.Throwable -> L37
            goto L4d
        L37:
            r0 = move-exception
        L38:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "NoSuchFieldException: "
            r5.<init>(r6)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
        L4d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "mPmFidld = "
            r0.<init>(r5)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            if (r4 == 0) goto L67
            r0 = 1
            r4.setAccessible(r0)
            r4.set(r1, r8)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: du4.i.d(java.lang.Object):void");
    }
}
