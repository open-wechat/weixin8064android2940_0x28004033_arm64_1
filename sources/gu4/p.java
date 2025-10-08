package gu4;

/* loaded from: classes6.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[Catch: all -> 0x00a2, TryCatch #0 {, blocks: (B:4:0x0010, B:6:0x0017, B:9:0x0020, B:10:0x002b, B:18:0x004b, B:20:0x0051, B:22:0x0064, B:23:0x006c, B:16:0x0032), top: B:29:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.ServiceConnection a(android.content.Intent r7, android.content.ServiceConnection r8) {
        /*
            r6 = this;
            java.lang.String r0 = "hold service conn: "
            java.lang.String r1 = "get service info err: "
            java.lang.String r2 = "intent"
            kotlin.jvm.internal.o.g(r7, r2)
            java.lang.String r2 = "sb"
            kotlin.jvm.internal.o.g(r8, r2)
            monitor-enter(r6)
            android.content.ComponentName r7 = r7.getComponent()     // Catch: java.lang.Throwable -> La2
            r2 = 0
            if (r7 == 0) goto L49
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> La2
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: java.lang.Throwable -> La2
            if (r3 == 0) goto L49
            r4 = 0
            android.content.pm.ServiceInfo r7 = r3.getServiceInfo(r7, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L30 java.lang.Throwable -> La2
            java.lang.String r3 = "getServiceInfo(...)"
            kotlin.jvm.internal.o.f(r7, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L30 java.lang.Throwable -> La2
            java.lang.String r3 = r7.processName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L30 java.lang.Throwable -> La2
            java.lang.String r7 = r7.name     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e java.lang.Throwable -> La2
            goto L4b
        L2e:
            r7 = move-exception
            goto L32
        L30:
            r7 = move-exception
            r3 = r2
        L32:
            java.lang.String r4 = "MicoMsg.proc.ServiceConnection"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La2
            r5.<init>(r1)     // Catch: java.lang.Throwable -> La2
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> La2
            r5.append(r7)     // Catch: java.lang.Throwable -> La2
            java.lang.String r7 = r5.toString()     // Catch: java.lang.Throwable -> La2
            com.tencent.mm.sdk.platformtools.m2.s(r4, r7, r2)     // Catch: java.lang.Throwable -> La2
            r7 = r2
            goto L4b
        L49:
            r7 = r2
            r3 = r7
        L4b:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> La2
            if (r1 != 0) goto La0
            gu4.p r1 = gu4.q.f256207d     // Catch: java.lang.Throwable -> La2
            oh5.g r1 = gu4.q.f256208e     // Catch: java.lang.Throwable -> La2
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> La2
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> La2
            kotlin.jvm.internal.o.d(r3)     // Catch: java.lang.Throwable -> La2
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> La2
            if (r4 != 0) goto L6c
            java.util.LinkedList r4 = new java.util.LinkedList     // Catch: java.lang.Throwable -> La2
            r4.<init>()     // Catch: java.lang.Throwable -> La2
            r1.put(r3, r4)     // Catch: java.lang.Throwable -> La2
        L6c:
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> La2
            java.lang.String r1 = "MicoMsg.proc.ServiceConnection"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La2
            r5.<init>(r0)     // Catch: java.lang.Throwable -> La2
            r5.append(r7)     // Catch: java.lang.Throwable -> La2
            r0 = 64
            r5.append(r0)     // Catch: java.lang.Throwable -> La2
            int r0 = r8.hashCode()     // Catch: java.lang.Throwable -> La2
            r5.append(r0)     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = ", proc="
            r5.append(r0)     // Catch: java.lang.Throwable -> La2
            r5.append(r3)     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> La2
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)     // Catch: java.lang.Throwable -> La2
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Throwable -> La2
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> La2
            r1.<init>(r8)     // Catch: java.lang.Throwable -> La2
            r0.<init>(r7, r1)     // Catch: java.lang.Throwable -> La2
            r4.add(r0)     // Catch: java.lang.Throwable -> La2
        La0:
            monitor-exit(r6)
            return r8
        La2:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gu4.p.a(android.content.Intent, android.content.ServiceConnection):android.content.ServiceConnection");
    }
}
