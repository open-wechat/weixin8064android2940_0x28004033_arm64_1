package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import java.io.IOException;

/* loaded from: classes6.dex */
public abstract class k1 {
    public static boolean a(String str, String str2, boolean z16) throws Throwable {
        if (x8.K0(str)) {
            return false;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (!r6Var.m()) {
            return false;
        }
        com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str2));
        if (r6Var.x()) {
            if (!r6Var2.x() && r6Var2.m()) {
                return false;
            }
            d(str, str2);
            if (!z16) {
                return true;
            }
            r6Var.l();
            return true;
        }
        if (!r6Var.w()) {
            return true;
        }
        if (!r6Var2.m()) {
            r6Var2.H();
        }
        if (!r6Var2.w()) {
            return false;
        }
        String[] strArrB = r6Var.B();
        for (int i16 = 0; i16 < strArrB.length; i16++) {
            a(str + "/" + strArrB[i16], str2 + "/" + strArrB[i16], z16);
        }
        return true;
    }

    public static boolean b(Context context, String str, String str2) {
        int i16 = 0;
        try {
            return c(context.getAssets().open(str), str2, false);
        } catch (IOException unused) {
            m2.e("MicroMsg.SDK.FilesCopy", "copy assets file srcpath=%s to=%s failed, try pattern now", str, str2);
            while (true) {
                try {
                    if (!c(context.getAssets().open(str + "." + i16), str2, true)) {
                        break;
                    }
                    i16++;
                } catch (IOException unused2) {
                }
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(java.io.InputStream r8, java.lang.String r9, boolean r10) throws java.io.IOException {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.SDK.FilesCopy"
            r2 = 0
            r3 = 0
            int r4 = r8.available()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            java.io.OutputStream r3 = com.tencent.mm.vfs.w6.L(r9, r10)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            r5 = 16384(0x4000, float:2.2959E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
        L12:
            int r6 = r8.read(r5)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            r7 = -1
            if (r6 == r7) goto L1d
            r3.write(r5, r2, r6)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            goto L12
        L1d:
            r5 = 1
            if (r10 == 0) goto L21
            goto L3b
        L21:
            com.tencent.mm.vfs.r6 r10 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            com.tencent.mm.vfs.z7 r9 = com.tencent.mm.vfs.z7.a(r9)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            r10.<init>(r9)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            boolean r9 = r10.m()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            if (r9 == 0) goto L3a
            long r6 = (long) r4     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            long r9 = r10.z()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 != 0) goto L3a
            goto L3b
        L3a:
            r5 = r2
        L3b:
            r8.close()     // Catch: java.io.IOException -> L3f
            goto L46
        L3f:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r9)
            r5 = r2
        L46:
            if (r3 == 0) goto L53
            r3.close()     // Catch: java.io.IOException -> L4c
            goto L53
        L4c:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r9)
            goto L76
        L53:
            r2 = r5
            goto L76
        L55:
            r9 = move-exception
            goto L59
        L57:
            r9 = move-exception
            goto L77
        L59:
            java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L57
            com.tencent.mm.sdk.platformtools.m2.n(r1, r9, r0, r10)     // Catch: java.lang.Throwable -> L57
            if (r8 == 0) goto L6a
            r8.close()     // Catch: java.io.IOException -> L64
            goto L6a
        L64:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r9)
        L6a:
            if (r3 == 0) goto L76
            r3.close()     // Catch: java.io.IOException -> L70
            goto L76
        L70:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r9)
        L76:
            return r2
        L77:
            if (r8 == 0) goto L83
            r8.close()     // Catch: java.io.IOException -> L7d
            goto L83
        L7d:
            r8 = move-exception
            java.lang.Object[] r10 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r10)
        L83:
            if (r3 == 0) goto L8f
            r3.close()     // Catch: java.io.IOException -> L89
            goto L8f
        L89:
            r8 = move-exception
            java.lang.Object[] r10 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r10)
        L8f:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.k1.c(java.io.InputStream, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(java.lang.String r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            r2 = 0
            java.lang.String r3 = "MicroMsg.SDK.FilesCopy"
            r4 = 0
            if (r1 != 0) goto L96
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r1 == 0) goto L14
            goto L96
        L14:
            boolean r1 = r8.equals(r9)
            r5 = 1
            if (r1 == 0) goto L1c
            return r5
        L1c:
            java.io.InputStream r8 = com.tencent.mm.vfs.w6.F(r8)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            java.io.OutputStream r2 = com.tencent.mm.vfs.w6.L(r9, r4)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r9 = 16384(0x4000, float:2.2959E-41)
            byte[] r9 = new byte[r9]     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
        L28:
            int r1 = r8.read(r9)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r6 = -1
            if (r1 == r6) goto L33
            r2.write(r9, r4, r1)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            goto L28
        L33:
            r8.close()     // Catch: java.io.IOException -> L37
            goto L3e
        L37:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r8, r0, r9)
            r5 = r4
        L3e:
            if (r2 == 0) goto L4b
            r2.close()     // Catch: java.io.IOException -> L44
            goto L4b
        L44:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r8, r0, r9)
            goto L7b
        L4b:
            r4 = r5
            goto L7b
        L4d:
            r9 = move-exception
            goto L51
        L4f:
            r9 = move-exception
            goto L55
        L51:
            r7 = r2
            r2 = r8
            r8 = r7
            goto L7d
        L55:
            r7 = r2
            r2 = r8
            r8 = r7
            goto L5e
        L59:
            r9 = move-exception
            r8 = r2
            goto L7d
        L5c:
            r9 = move-exception
            r8 = r2
        L5e:
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L7c
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r0, r1)     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto L6f
            r2.close()     // Catch: java.io.IOException -> L69
            goto L6f
        L69:
            r9 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r0, r1)
        L6f:
            if (r8 == 0) goto L7b
            r8.close()     // Catch: java.io.IOException -> L75
            goto L7b
        L75:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r8, r0, r9)
        L7b:
            return r4
        L7c:
            r9 = move-exception
        L7d:
            if (r2 == 0) goto L89
            r2.close()     // Catch: java.io.IOException -> L83
            goto L89
        L83:
            r1 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r0, r2)
        L89:
            if (r8 == 0) goto L95
            r8.close()     // Catch: java.io.IOException -> L8f
            goto L95
        L8f:
            r8 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r8, r0, r1)
        L95:
            throw r9
        L96:
            java.lang.String r8 = "copy file but src path or dest path is null, return false."
            com.tencent.mm.sdk.platformtools.m2.s(r3, r8, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.k1.d(java.lang.String, java.lang.String):boolean");
    }
}
