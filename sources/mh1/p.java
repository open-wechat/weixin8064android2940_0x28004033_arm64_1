package mh1;

/* loaded from: classes11.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f304964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f304966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, String str, String str2) {
        super(0);
        this.f304964d = rVar;
        this.f304965e = str;
        this.f304966f = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008e, code lost:
    
        return r11;
     */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.InterruptedException, java.io.FileNotFoundException {
        /*
            r14 = this;
            java.lang.String r0 = ", e="
            java.lang.String r1 = ", name="
            java.lang.String r2 = "uri="
            java.lang.String r3 = r14.f304966f
            mh1.r r4 = r14.f304964d
            java.lang.String r5 = "WxDocumentFile"
            r6 = 0
            r7 = r6
        Lf:
            int r8 = r7 + 1
            r9 = 3
            r10 = 0
            if (r7 >= r9) goto L8e
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            android.net.Uri r11 = r4.f304971a     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            java.lang.String r12 = r14.f304965e     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            android.net.Uri r11 = android.provider.DocumentsContract.createDocument(r7, r11, r12, r3)     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            if (r11 == 0) goto L46
            java.lang.String r12 = r11.getPath()     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            if (r12 == 0) goto L46
            int r13 = r12.length()     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            if (r13 <= r9) goto L46
            java.lang.String r9 = ")"
            boolean r9 = wk5.i0.l(r12, r9, r6)     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            if (r9 == 0) goto L46
            android.provider.DocumentsContract.deleteDocument(r7, r11)     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            java.lang.String r7 = "create invalid file %s"
            java.lang.Object[] r9 = new java.lang.Object[]{r11}     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r9)     // Catch: java.lang.Exception -> L48 java.io.FileNotFoundException -> L67
            goto L8e
        L46:
            r10 = r11
            goto L8e
        L48:
            r7 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r2)
            android.net.Uri r11 = r4.f304971a
            r9.append(r11)
            r9.append(r1)
            r9.append(r3)
            r9.append(r0)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r10)
            goto L85
        L67:
            r7 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r2)
            android.net.Uri r11 = r4.f304971a
            r9.append(r11)
            r9.append(r1)
            r9.append(r3)
            r9.append(r0)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r10)
        L85:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
            r9 = 1
            r7.sleep(r9)
            r7 = r8
            goto Lf
        L8e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: mh1.p.invoke():java.lang.Object");
    }
}
