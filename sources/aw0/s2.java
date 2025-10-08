package aw0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public abstract class s2 {
    public static String a(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() < 2) {
                sb6.append(0);
            }
            sb6.append(hexString);
        }
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0062 A[LOOP:0: B:65:0x0037->B:80:0x0062, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.lang.String r12) {
        /*
            java.lang.String r0 = "video/hevc"
            boolean r1 = com.tencent.mm.vfs.w6.k(r12)
            r2 = 0
            if (r1 != 0) goto Lb
            return r2
        Lb:
            java.lang.Object[] r1 = new java.lang.Object[]{r12}
            java.lang.String r3 = "MicroMsg.VideoFile"
            java.lang.String r4 = "check is h265 video %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r1)
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.d0 r5 = iw1.d0.clicfg_videofile_ish265_use_native
            oy1.e r1 = (oy1.e) r1
            r6 = 1
            int r1 = r1.sa(r5, r6)
            if (r1 != 0) goto L81
            r1 = 0
            fo.c r5 = new fo.c     // Catch: java.lang.Throwable -> L6c
            r5.<init>()     // Catch: java.lang.Throwable -> L6c
            r5.k(r12)     // Catch: java.lang.Throwable -> L69
            int r7 = r5.d()     // Catch: java.lang.Throwable -> L69
            r8 = r2
        L37:
            if (r8 >= r7) goto L65
            android.media.MediaFormat r9 = r5.e(r8)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r10 = "mime"
            java.lang.String r9 = r9.getString(r10)     // Catch: java.lang.Throwable -> L4f
            boolean r10 = r0.equalsIgnoreCase(r9)     // Catch: java.lang.Throwable -> L4d
            if (r10 == 0) goto L58
            r5.g()
            return r6
        L4d:
            r10 = move-exception
            goto L51
        L4f:
            r10 = move-exception
            r9 = r1
        L51:
            java.lang.Object[] r11 = new java.lang.Object[]{r12}     // Catch: java.lang.Throwable -> L69
            com.tencent.mm.sdk.platformtools.m2.n(r3, r10, r4, r11)     // Catch: java.lang.Throwable -> L69
        L58:
            boolean r9 = r0.equalsIgnoreCase(r9)     // Catch: java.lang.Throwable -> L69
            if (r9 == 0) goto L62
            r5.g()
            return r6
        L62:
            int r8 = r8 + 1
            goto L37
        L65:
            r5.g()
            goto L79
        L69:
            r0 = move-exception
            r1 = r5
            goto L6d
        L6c:
            r0 = move-exception
        L6d:
            java.lang.Object[] r12 = new java.lang.Object[]{r12}     // Catch: java.lang.Throwable -> L7a
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r4, r12)     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L79
            r1.g()
        L79:
            return r2
        L7a:
            r12 = move-exception
            if (r1 == 0) goto L80
            r1.g()
        L80:
            throw r12
        L81:
            boolean r12 = com.tencent.mm.plugin.sight.base.SightVideoJNI.isH265VideoVFS(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.s2.b(java.lang.String):boolean");
    }

    public static boolean c(String str) throws IOException {
        if (x8.K0(str)) {
            return false;
        }
        InputStream inputStreamF = null;
        try {
            try {
                inputStreamF = w6.F(str);
                byte[] bArr = new byte[10];
                inputStreamF.read(bArr, 0, 10);
                String strA = a(bArr);
                if (!x8.K0(strA)) {
                    if (strA.toUpperCase().contains("00000014667479707174")) {
                        try {
                            inputStreamF.close();
                        } catch (IOException unused) {
                        }
                        return true;
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoFile", "exception:%s", c4.c(e16));
                if (inputStreamF != null) {
                }
            }
            try {
                inputStreamF.close();
            } catch (IOException unused2) {
            }
            return false;
        } catch (Throwable th6) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused3) {
                }
            }
            throw th6;
        }
    }
}
