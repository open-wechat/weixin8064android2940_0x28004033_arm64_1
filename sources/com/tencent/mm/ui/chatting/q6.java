package com.tencent.mm.ui.chatting;

/* loaded from: classes8.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t6 f190064d;

    public q6(t6 t6Var) {
        this.f190064d = t6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = "mQQMailRedirectUrl: %s download url:%s, md5:%s"
            com.tencent.mm.ui.chatting.t6 r1 = r10.f190064d
            java.lang.String r2 = "MicroMsg.ChattingQQMailFooterHandler"
            r3 = 0
            r4 = 0
            java.net.URL r5 = new java.net.URL     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            java.lang.String r6 = r1.f190188l     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            java.net.URLConnection r5 = r5.openConnection()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            r5.setInstanceFollowRedirects(r3)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r5.connect()     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            java.lang.String r6 = "Location"
            java.lang.String r6 = r5.getHeaderField(r6)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r1.f190189m = r6     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            java.io.InputStream r6 = r5.getInputStream()     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            java.lang.String r7 = "Content-Length"
            r8 = -1
            int r7 = r5.getHeaderFieldInt(r7, r8)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            if (r7 > 0) goto L39
            java.lang.String r7 = "error content-length"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r4)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r6.close()     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            goto L6a
        L39:
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r6.read(r7)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r6.close()     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            android.content.Context r6 = r1.f190178b     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            java.lang.String r8 = "rsa_public_key_forwx.pem"
            java.security.PublicKey r6 = rj.q.a(r6, r8)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            byte[] r7 = android.util.Base64.decode(r7, r3)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            java.lang.String r8 = "RSA/ECB/PKCS1Padding"
            javax.crypto.Cipher r8 = javax.crypto.Cipher.getInstance(r8)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r9 = 2
            r8.init(r9, r6)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            byte[] r6 = r8.doFinal(r7)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r1.f190190n = r7     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            com.tencent.mm.ui.chatting.o6 r6 = new com.tencent.mm.ui.chatting.o6     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
            com.tencent.mm.sdk.platformtools.x3.h(r6)     // Catch: java.lang.Throwable -> L8b java.lang.Exception -> L8d
        L6a:
            java.io.InputStream r3 = r5.getInputStream()     // Catch: java.lang.Exception -> L72
            r3.close()     // Catch: java.lang.Exception -> L72
            goto L7a
        L72:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r4)
        L7a:
            r5.disconnect()
            java.lang.String r3 = r1.f190188l
            java.lang.String r4 = r1.f190189m
            java.lang.String r1 = r1.f190190n
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r4, r1}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            goto Lc6
        L8b:
            r3 = move-exception
            goto Lc7
        L8d:
            r6 = move-exception
            goto L95
        L8f:
            r3 = move-exception
            r5 = r4
            goto Lc7
        L92:
            r5 = move-exception
            r6 = r5
            r5 = r4
        L95:
            java.lang.String r7 = ""
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.sdk.platformtools.m2.n(r2, r6, r7, r3)     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.ui.chatting.p6 r3 = new com.tencent.mm.ui.chatting.p6     // Catch: java.lang.Throwable -> L8b
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.sdk.platformtools.x3.h(r3)     // Catch: java.lang.Throwable -> L8b
            if (r5 == 0) goto Lc6
            java.io.InputStream r3 = r5.getInputStream()     // Catch: java.lang.Exception -> Lae
            r3.close()     // Catch: java.lang.Exception -> Lae
            goto Lb6
        Lae:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r3, r4)
        Lb6:
            r5.disconnect()
            java.lang.String r3 = r1.f190188l
            java.lang.String r4 = r1.f190189m
            java.lang.String r1 = r1.f190190n
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r4, r1}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
        Lc6:
            return
        Lc7:
            if (r5 == 0) goto Le9
            java.io.InputStream r6 = r5.getInputStream()     // Catch: java.lang.Exception -> Ld1
            r6.close()     // Catch: java.lang.Exception -> Ld1
            goto Ld9
        Ld1:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r4)
        Ld9:
            r5.disconnect()
            java.lang.String r4 = r1.f190188l
            java.lang.String r5 = r1.f190189m
            java.lang.String r1 = r1.f190190n
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r5, r1}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
        Le9:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.q6.run():void");
    }
}
