package tl4;

/* loaded from: classes11.dex */
public class b0 {

    /* renamed from: b, reason: collision with root package name */
    public static volatile b0 f365595b;

    /* renamed from: a, reason: collision with root package name */
    public pl4.r f365596a = null;

    public static b0 b() {
        if (f365595b == null) {
            synchronized (b0.class) {
                if (f365595b == null) {
                    f365595b = new b0();
                }
            }
        }
        return f365595b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v5, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public pl4.r a() {
        /*
            r8 = this;
            pl4.r r0 = r8.f365596a
            if (r0 == 0) goto L5
            return r0
        L5:
            nt0.e r0 = nt0.n8.b()
            com.tencent.mm.storage.r2 r0 = r0.q()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_WENOTE_KEEP_TOP_DATA_STRING_SYNC
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.m(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = 0
            if (r1 == 0) goto L1f
            return r2
        L1f:
            byte[] r0 = com.tencent.mm.sdk.platformtools.x8.h(r0)
            int r1 = r0.length
            if (r1 > 0) goto L27
            return r2
        L27:
            java.lang.String r1 = "toObject close exception:%s"
            java.lang.String r3 = "WNNoteKeepTopManager"
            int r4 = r0.length
            if (r4 > 0) goto L30
            goto L7f
        L30:
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            java.io.ObjectInputStream r0 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            java.lang.Object r5 = r0.readObject()     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L89
            pl4.r r5 = (pl4.r) r5     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L89
            r0.close()     // Catch: java.lang.Exception -> L47
            r4.close()     // Catch: java.lang.Exception -> L47
            goto L4f
        L47:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r0)
        L4f:
            r2 = r5
            goto L7f
        L51:
            r5 = move-exception
            goto L60
        L53:
            r0 = move-exception
            goto L8d
        L55:
            r0 = move-exception
            r5 = r0
            r0 = r2
            goto L60
        L59:
            r0 = move-exception
            r4 = r2
            goto L8d
        L5c:
            r0 = move-exception
            r5 = r0
            r0 = r2
            r4 = r0
        L60:
            java.lang.String r6 = "toObject exception:%s"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L89
            com.tencent.mm.sdk.platformtools.m2.e(r3, r6, r5)     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L72
            r0.close()     // Catch: java.lang.Exception -> L70
            goto L72
        L70:
            r0 = move-exception
            goto L78
        L72:
            if (r4 == 0) goto L7f
            r4.close()     // Catch: java.lang.Exception -> L70
            goto L7f
        L78:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r0)
        L7f:
            r8.f365596a = r2
            if (r2 == 0) goto L86
            r2.a()
        L86:
            pl4.r r0 = r8.f365596a
            return r0
        L89:
            r2 = move-exception
            r7 = r2
            r2 = r0
            r0 = r7
        L8d:
            if (r2 == 0) goto L95
            r2.close()     // Catch: java.lang.Exception -> L93
            goto L95
        L93:
            r2 = move-exception
            goto L9b
        L95:
            if (r4 == 0) goto La2
            r4.close()     // Catch: java.lang.Exception -> L93
            goto La2
        L9b:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r2)
        La2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.b0.a():pl4.r");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab A[Catch: Exception -> 0x00a7, TRY_LEAVE, TryCatch #5 {Exception -> 0x00a7, blocks: (B:50:0x00a3, B:54:0x00ab), top: B:62:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(pl4.r r7) {
        /*
            r6 = this;
            r6.f365596a = r7
            java.lang.String r0 = "toByteArray close exception:%s"
            java.lang.String r1 = "WNNoteKeepTopManager"
            r2 = 0
            if (r7 != 0) goto Lb
            goto L5d
        Lb:
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3b
            r3.<init>()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3b
            java.io.ObjectOutputStream r4 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            r4.writeObject(r7)     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L9f
            r4.flush()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L9f
            byte[] r2 = r3.toByteArray()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L9f
            r4.close()     // Catch: java.lang.Exception -> L26
            r3.close()     // Catch: java.lang.Exception -> L26
            goto L5d
        L26:
            r7 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r7)
            goto L5d
        L2f:
            r7 = move-exception
            goto L3e
        L31:
            r7 = move-exception
            goto La1
        L34:
            r7 = move-exception
            r4 = r2
            goto L3e
        L37:
            r7 = move-exception
            r3 = r2
            goto La1
        L3b:
            r7 = move-exception
            r3 = r2
            r4 = r3
        L3e:
            java.lang.String r5 = "toByteArray exception:%s"
            java.lang.Object[] r7 = new java.lang.Object[]{r7}     // Catch: java.lang.Throwable -> L9f
            com.tencent.mm.sdk.platformtools.m2.e(r1, r5, r7)     // Catch: java.lang.Throwable -> L9f
            if (r4 == 0) goto L50
            r4.close()     // Catch: java.lang.Exception -> L4e
            goto L50
        L4e:
            r7 = move-exception
            goto L56
        L50:
            if (r3 == 0) goto L5d
            r3.close()     // Catch: java.lang.Exception -> L4e
            goto L5d
        L56:
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r7)
        L5d:
            java.lang.String r7 = ""
            if (r2 == 0) goto L69
            int r0 = r2.length
            if (r0 <= 0) goto L69
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.x8.l(r2)
            goto L6a
        L69:
            r0 = r7
        L6a:
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            pl4.r r3 = r6.f365596a
            if (r3 == 0) goto L76
            java.lang.String r3 = r3.a()
            goto L78
        L76:
            java.lang.String r3 = "null"
        L78:
            r4 = 0
            r2[r4] = r3
            java.lang.String r3 = "setCurrentTopItem item: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            java.lang.String r2 = "setCurrentTopItem itemStr: %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            nt0.e r1 = nt0.n8.b()
            com.tencent.mm.storage.r2 r1 = r1.q()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_WENOTE_KEEP_TOP_DATA_STRING_SYNC
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r0 != 0) goto L9a
            goto L9b
        L9a:
            r7 = r0
        L9b:
            r1.x(r2, r7)
            return
        L9f:
            r7 = move-exception
            r2 = r4
        La1:
            if (r2 == 0) goto La9
            r2.close()     // Catch: java.lang.Exception -> La7
            goto La9
        La7:
            r2 = move-exception
            goto Laf
        La9:
            if (r3 == 0) goto Lb6
            r3.close()     // Catch: java.lang.Exception -> La7
            goto Lb6
        Laf:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
        Lb6:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.b0.c(pl4.r):void");
    }
}
