package com.tencent.mm.plugin.downloader.model;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class n0 {

    /* renamed from: a */
    public static final Set f91725a = new HashSet();

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0089, code lost:
    
        r2.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r11, java.util.LinkedList r12) throws java.io.IOException {
        /*
            r0 = 0
            r1 = 1
            r2 = 0
            com.tencent.mm.vfs.z7 r11 = com.tencent.mm.vfs.z7.a(r11)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            java.io.RandomAccessFile r2 = com.tencent.mm.vfs.w6.B(r11, r0)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            java.lang.String r11 = "MD5"
            java.security.MessageDigest r11 = java.security.MessageDigest.getInstance(r11)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
        L15:
            boolean r3 = r12.hasNext()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            if (r3 == 0) goto L88
            java.lang.Object r3 = r12.next()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            ks1.a r3 = (ks1.a) r3     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            long r4 = r3.f293859d     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            r2.seek(r4)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            long r4 = r3.f293860e     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            long r6 = r3.f293859d     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            long r4 = r4 - r6
            r6 = 1
            long r4 = r4 + r6
            r6 = 2048(0x800, double:1.012E-320)
            long r6 = java.lang.Math.min(r6, r4)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            byte[] r7 = new byte[r6]     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
        L37:
            r8 = 0
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 <= 0) goto L4f
            long r8 = (long) r6     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            long r8 = java.lang.Math.min(r8, r4)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            int r8 = (int) r8     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            int r8 = r2.read(r7, r0, r8)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            if (r8 < 0) goto L4f
            long r9 = (long) r8     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            long r4 = r4 - r9
            r11.update(r7, r0, r8)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            goto L37
        L4f:
            byte[] r4 = r11.digest()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            if (r4 != 0) goto L56
            goto L15
        L56:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            r6 = 32
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            r6 = r0
        L5e:
            int r7 = r4.length     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            if (r6 >= r7) goto L77
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 + 256
            r8 = 16
            java.lang.String r7 = java.lang.Integer.toString(r7, r8)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            java.lang.String r7 = r7.substring(r1)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            r5.append(r7)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            int r6 = r6 + 1
            goto L5e
        L77:
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            java.lang.String r4 = r4.trim()     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            java.lang.String r3 = r3.f293861f     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            boolean r3 = r4.equals(r3)     // Catch: java.lang.Throwable -> L8e java.lang.Exception -> L90
            if (r3 != 0) goto L15
            goto L89
        L88:
            r0 = r1
        L89:
            r2.close()     // Catch: java.io.IOException -> L8c
        L8c:
            r1 = r0
            goto L9f
        L8e:
            r11 = move-exception
            goto La0
        L90:
            r11 = move-exception
            java.lang.String r12 = "MicroMsg.FileDownloadMD5Manager"
            java.lang.String r3 = ""
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L8e
            com.tencent.mm.sdk.platformtools.m2.n(r12, r11, r3, r0)     // Catch: java.lang.Throwable -> L8e
            if (r2 == 0) goto L9f
            r2.close()     // Catch: java.io.IOException -> L9f
        L9f:
            return r1
        La0:
            if (r2 == 0) goto La5
            r2.close()     // Catch: java.io.IOException -> La5
        La5:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader.model.n0.a(java.lang.String, java.util.LinkedList):boolean");
    }

    public static boolean b(os1.a aVar) {
        if (aVar != null && aVar.field_sectionMd5Byte != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ks1.q qVar = new ks1.q();
            try {
                qVar.parseFrom(aVar.field_sectionMd5Byte);
                boolean zA = a(aVar.field_filePath, qVar.f293946d);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadMD5Manager", "sectionMd5Check, costTime = %d, ret = %b", Long.valueOf(jCurrentTimeMillis2), Boolean.valueOf(zA));
                ns1.b.c(111, new ns1.c(aVar.field_appId, aVar.field_downloadId, "", jCurrentTimeMillis2, aVar.field_reserveInWifi ? 1 : 0));
                return zA;
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FileDownloadMD5Manager", e16, "", new Object[0]);
            }
        }
        return true;
    }
}
