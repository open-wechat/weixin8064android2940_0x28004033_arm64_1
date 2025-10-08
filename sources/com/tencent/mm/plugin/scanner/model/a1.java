package com.tencent.mm.plugin.scanner.model;

import android.content.Context;

/* loaded from: classes6.dex */
public final class a1 {

    /* renamed from: a */
    public static final a1 f149479a = new a1();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a2 A[Catch: Exception -> 0x00a5, TRY_LEAVE, TryCatch #6 {Exception -> 0x00a5, blocks: (B:111:0x009d, B:113:0x00a2), top: B:120:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.scanner.model.a1 r6, android.content.res.AssetManager r7, java.lang.String r8, java.lang.String r9, boolean r10) throws java.lang.Throwable {
        /*
            r6.getClass()
            java.lang.String r6 = "MicroMsg.ScanAssetsManager"
            r0 = 0
            r1 = 0
            com.tencent.mm.vfs.r6 r2 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            com.tencent.mm.vfs.z7 r9 = com.tencent.mm.vfs.z7.a(r9)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            boolean r9 = r2.m()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            if (r9 != 0) goto L1a
            r2.k()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            goto L3c
        L1a:
            if (r10 == 0) goto L3c
            long r9 = r2.z()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            r3 = 0
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 <= 0) goto L3c
            long r9 = com.tencent.mm.sdk.platformtools.a3.f()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 <= 0) goto L3c
            long r9 = r2.y()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            long r3 = com.tencent.mm.sdk.platformtools.a3.f()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 <= 0) goto L3c
            goto L99
        L3c:
            java.io.InputStream r7 = r7.open(r8)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L85
            java.io.OutputStream r9 = com.tencent.mm.vfs.w6.I(r2)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7d
            r10 = 1024(0x400, float:1.435E-42)
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
        L48:
            int r1 = r7.read(r10)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r3 = -1
            if (r1 != r3) goto L6e
            r9.flush()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.String r10 = "copyFileFromAssets %s successfully, file len: %d"
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r1[r0] = r8     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            long r2 = r2.z()     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            java.lang.Long r8 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r2 = 1
            r1[r2] = r8     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            com.tencent.mm.sdk.platformtools.m2.j(r6, r10, r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            r7.close()     // Catch: java.lang.Exception -> L99
            r9.close()     // Catch: java.lang.Exception -> L99
            goto L99
        L6e:
            r9.write(r10, r0, r1)     // Catch: java.lang.Throwable -> L72 java.lang.Exception -> L75
            goto L48
        L72:
            r6 = move-exception
            r1 = r9
            goto L79
        L75:
            r8 = move-exception
            r1 = r9
            goto L7e
        L78:
            r6 = move-exception
        L79:
            r5 = r1
            r1 = r7
            r7 = r5
            goto L9b
        L7d:
            r8 = move-exception
        L7e:
            r5 = r1
            r1 = r7
            r7 = r5
            goto L88
        L82:
            r6 = move-exception
            r7 = r1
            goto L9b
        L85:
            r7 = move-exception
            r8 = r7
            r7 = r1
        L88:
            java.lang.String r9 = "copyFileFromAssets exception"
            java.lang.Object[] r10 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.sdk.platformtools.m2.n(r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L9a
            if (r1 == 0) goto L94
            r1.close()     // Catch: java.lang.Exception -> L99
        L94:
            if (r7 == 0) goto L99
            r7.close()     // Catch: java.lang.Exception -> L99
        L99:
            return
        L9a:
            r6 = move-exception
        L9b:
            if (r1 == 0) goto La0
            r1.close()     // Catch: java.lang.Exception -> La5
        La0:
            if (r7 == 0) goto La5
            r7.close()     // Catch: java.lang.Exception -> La5
        La5:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.a1.a(com.tencent.mm.plugin.scanner.model.a1, android.content.res.AssetManager, java.lang.String, java.lang.String, boolean):void");
    }

    public final String b(Context context) {
        return context.getFilesDir().getParent() + "/scan_goods/";
    }
}
