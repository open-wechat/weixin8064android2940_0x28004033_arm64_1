package go3;

/* loaded from: classes6.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f255023d = new q1();

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r11 = this;
            java.lang.String r0 = "MicroMsg.ScanDebugUtil"
            r1 = 0
            java.util.ArrayList r2 = go3.a2.f254825h     // Catch: java.lang.Exception -> Le9
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> Le9
        L9:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> Le9
            r4 = 0
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> Le9
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> Le9
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
            r5.<init>()     // Catch: java.lang.Exception -> Le9
            java.lang.String r6 = "checkRemoveUnusedQBarModelFile current: "
            r5.append(r6)     // Catch: java.lang.Exception -> Le9
            r5.append(r3)     // Catch: java.lang.Exception -> Le9
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Exception -> Le9
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r4)     // Catch: java.lang.Exception -> Le9
            goto L9
        L2b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
            r2.<init>()     // Catch: java.lang.Exception -> Le9
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> Le9
            java.io.File r3 = r3.getFilesDir()     // Catch: java.lang.Exception -> Le9
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Exception -> Le9
            r2.append(r3)     // Catch: java.lang.Exception -> Le9
            java.lang.String r3 = "/qbar/"
            r2.append(r3)     // Catch: java.lang.Exception -> Le9
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Le9
            r3 = 1
            java.lang.Iterable r5 = com.tencent.mm.vfs.w6.t(r2, r3)     // Catch: java.lang.Exception -> Le9
            if (r5 == 0) goto L9b
            java.util.Iterator r6 = r5.iterator()     // Catch: java.lang.Exception -> Le9
        L51:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Exception -> Le9
            if (r7 == 0) goto L9b
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Exception -> Le9
            com.tencent.mm.vfs.x1 r7 = (com.tencent.mm.vfs.x1) r7     // Catch: java.lang.Exception -> Le9
            boolean r8 = r7.f199922f     // Catch: java.lang.Exception -> Le9
            java.lang.String r7 = r7.f199917a
            if (r8 == 0) goto L64
            goto L51
        L64:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
            r8.<init>()     // Catch: java.lang.Exception -> Le9
            r8.append(r2)     // Catch: java.lang.Exception -> Le9
            r8.append(r7)     // Catch: java.lang.Exception -> Le9
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> Le9
            java.util.ArrayList r9 = go3.a2.f254825h     // Catch: java.lang.Exception -> Le9
            boolean r9 = r9.contains(r8)     // Catch: java.lang.Exception -> Le9
            if (r9 != 0) goto L51
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
            r9.<init>()     // Catch: java.lang.Exception -> Le9
            java.lang.String r10 = "checkRemoveUnusedQBarModelFile deleteFile: "
            r9.append(r10)     // Catch: java.lang.Exception -> Le9
            r9.append(r7)     // Catch: java.lang.Exception -> Le9
            java.lang.String r7 = ", fullPath: "
            r9.append(r7)     // Catch: java.lang.Exception -> Le9
            r9.append(r8)     // Catch: java.lang.Exception -> Le9
            java.lang.String r7 = r9.toString()     // Catch: java.lang.Exception -> Le9
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r4)     // Catch: java.lang.Exception -> Le9
            com.tencent.mm.vfs.w6.h(r8)     // Catch: java.lang.Exception -> Le9
            goto L51
        L9b:
            if (r5 == 0) goto Lf1
            java.util.Iterator r4 = r5.iterator()     // Catch: java.lang.Exception -> Le9
        La1:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Exception -> Le9
            if (r5 == 0) goto Lf1
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Exception -> Le9
            com.tencent.mm.vfs.x1 r5 = (com.tencent.mm.vfs.x1) r5     // Catch: java.lang.Exception -> Le9
            boolean r6 = r5.f199922f     // Catch: java.lang.Exception -> Le9
            if (r6 == 0) goto La1
            com.tencent.mm.vfs.r6 r6 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Exception -> Le9
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
            r7.<init>()     // Catch: java.lang.Exception -> Le9
            r7.append(r2)     // Catch: java.lang.Exception -> Le9
            java.lang.String r5 = r5.f199917a     // Catch: java.lang.Exception -> Le9
            r7.append(r5)     // Catch: java.lang.Exception -> Le9
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Exception -> Le9
            r6.<init>(r5)     // Catch: java.lang.Exception -> Le9
            boolean r5 = r6.w()     // Catch: java.lang.Exception -> Le9
            if (r5 == 0) goto La1
            com.tencent.mm.vfs.r6[] r5 = r6.E()     // Catch: java.lang.Exception -> Le9
            if (r5 == 0) goto Lde
            int r5 = r5.length     // Catch: java.lang.Exception -> Le9
            if (r5 != 0) goto Ld8
            r5 = r3
            goto Ld9
        Ld8:
            r5 = r1
        Ld9:
            if (r5 == 0) goto Ldc
            goto Lde
        Ldc:
            r5 = r1
            goto Ldf
        Lde:
            r5 = r3
        Ldf:
            if (r5 == 0) goto La1
            java.lang.String r5 = r6.o()     // Catch: java.lang.Exception -> Le9
            com.tencent.mm.vfs.w6.f(r5)     // Catch: java.lang.Exception -> Le9
            goto La1
        Le9:
            r2 = move-exception
            java.lang.String r3 = "checkRemoveUnusedQBarModelFile exception"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r2, r3, r1)
        Lf1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: go3.q1.run():void");
    }
}
