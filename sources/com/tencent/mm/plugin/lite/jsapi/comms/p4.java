package com.tencent.mm.plugin.lite.jsapi.comms;

/* loaded from: classes7.dex */
public class p4 implements jj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135141a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t4 f135142b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n4 f135143c;

    public p4(n4 n4Var, String str, t4 t4Var) {
        this.f135143c = n4Var;
        this.f135141a = str;
        this.f135142b = t4Var;
    }

    @Override // jj0.c
    public void a() {
        StringBuilder sb6 = new StringBuilder("[loadImageFromUrl] failed to load image from url:");
        String str = this.f135141a;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendAppMessage", sb6.toString(), null);
        ((n4$$d) this.f135142b).a(str, null, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // jj0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(rj0.i r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r0 = ""
            com.tencent.mm.plugin.lite.jsapi.comms.t4 r1 = r11.f135142b
            java.lang.String r2 = "LiteAppJsApiSendAppMessage"
            tj0.f r12 = r12.a()
            com.tencent.mm.plugin.lite.jsapi.comms.n4 r3 = r11.f135143c
            r3.getClass()
            java.lang.String r3 = "LiteAppImg"
            com.tencent.mm.vfs.r6 r3 = vj0.b.i0(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r3 = r3.o()
            r4.append(r3)
            java.lang.String r3 = "/"
            r4.append(r3)
            char[] r3 = com.tencent.mm.sdk.platformtools.z2.f182641a
            java.lang.String r3 = r11.f135141a
            byte[] r5 = r3.getBytes()
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.z2.b(r5)
            r4.append(r5)
            int r5 = r3.hashCode()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r6 = ".tmp"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 0
            r7 = 0
            java.io.OutputStream r8 = com.tencent.mm.vfs.w6.L(r5, r6)     // Catch: java.lang.Throwable -> La2 java.io.IOException -> La5
            byte[] r12 = r12.a()     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r8.write(r12)     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r8.flush()     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r12 = 480(0x1e0, float:6.73E-43)
            android.graphics.Bitmap r12 = com.tencent.mm.sdk.platformtools.x.O(r5, r12, r12, r6)     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            if (r12 == 0) goto L7f
            boolean r9 = r12.isRecycled()     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            if (r9 != 0) goto L7f
            android.graphics.Bitmap$CompressFormat r9 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r10 = 100
            com.tencent.mm.sdk.platformtools.x.z0(r12, r10, r9, r4, r6)     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r6 = r1
            com.tencent.mm.plugin.lite.jsapi.comms.n4$$d r6 = (com.tencent.mm.plugin.lite.jsapi.comms.n4$$d) r6     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r6.a(r3, r12, r4)     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            goto L8a
        L7d:
            r12 = move-exception
            goto La7
        L7f:
            java.lang.String r12 = "[loadImageFromUrl] bitmap is null or recycled"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r12, r7)     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r12 = r1
            com.tencent.mm.plugin.lite.jsapi.comms.n4$$d r12 = (com.tencent.mm.plugin.lite.jsapi.comms.n4$$d) r12     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
            r12.a(r3, r7, r0)     // Catch: java.io.IOException -> L7d java.lang.Throwable -> La0
        L8a:
            boolean r12 = com.tencent.mm.vfs.w6.k(r5)
            if (r12 == 0) goto L93
            com.tencent.mm.vfs.w6.h(r5)
        L93:
            r8.close()     // Catch: java.lang.Exception -> L97
            goto Lc4
        L97:
            r12 = move-exception
        L98:
            java.lang.String r12 = r12.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r12, r7)
            goto Lc4
        La0:
            r12 = move-exception
            goto Lc5
        La2:
            r12 = move-exception
            r8 = r7
            goto Lc5
        La5:
            r12 = move-exception
            r8 = r7
        La7:
            java.lang.String r12 = r12.getMessage()     // Catch: java.lang.Throwable -> La0
            com.tencent.mm.sdk.platformtools.m2.e(r2, r12, r7)     // Catch: java.lang.Throwable -> La0
            com.tencent.mm.plugin.lite.jsapi.comms.n4$$d r1 = (com.tencent.mm.plugin.lite.jsapi.comms.n4$$d) r1     // Catch: java.lang.Throwable -> La0
            r1.a(r3, r7, r0)     // Catch: java.lang.Throwable -> La0
            boolean r12 = com.tencent.mm.vfs.w6.k(r5)
            if (r12 == 0) goto Lbc
            com.tencent.mm.vfs.w6.h(r5)
        Lbc:
            if (r8 == 0) goto Lc4
            r8.close()     // Catch: java.lang.Exception -> Lc2
            goto Lc4
        Lc2:
            r12 = move-exception
            goto L98
        Lc4:
            return
        Lc5:
            boolean r0 = com.tencent.mm.vfs.w6.k(r5)
            if (r0 == 0) goto Lce
            com.tencent.mm.vfs.w6.h(r5)
        Lce:
            if (r8 == 0) goto Ldc
            r8.close()     // Catch: java.lang.Exception -> Ld4
            goto Ldc
        Ld4:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r7)
        Ldc:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.p4.b(rj0.i):void");
    }
}
