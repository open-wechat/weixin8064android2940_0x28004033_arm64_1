package com.tencent.mm.sdk.platformtools;

import android.os.StatFs;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class q7 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f182451a = {"vfat", "exfat", "fuse", "sdcardfs"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f182452b = {"/mnt/secure", "/mnt/asec", "/mnt/obb", "/dev/mapper", "/data/"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f182453c = {"/dev/block/vold"};

    public static String a(String str) {
        String str2 = "";
        if (x8.K0(str)) {
            return "";
        }
        ArrayList arrayListD = d();
        Iterator it = arrayListD.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            p7 p7Var = (p7) it.next();
            if (str.equals(p7Var.f182426b)) {
                str2 = p7Var.f182427c;
                break;
            }
        }
        m2.j("MicroMsg.SdcardUtil", "getFileSystem[%s] is [%s]", str, str2);
        if (!x8.K0(str2) || !str.contains("emulated")) {
            return str2;
        }
        String strSubstring = str.substring(str.lastIndexOf(47) + 1);
        int iO = x8.O(strSubstring, -1);
        m2.j("MicroMsg.SdcardUtil", "getFileSystem multiuser uid[%s][%d]", strSubstring, Integer.valueOf(iO));
        if (iO == -1) {
            return str2;
        }
        String strSubstring2 = str.substring(0, (str.length() - strSubstring.length()) - 1);
        if (x8.K0(strSubstring2)) {
            return str2;
        }
        Iterator it5 = arrayListD.iterator();
        while (it5.hasNext()) {
            p7 p7Var2 = (p7) it5.next();
            if (strSubstring2.equals(p7Var2.f182426b)) {
                String str3 = p7Var2.f182427c;
                m2.j("MicroMsg.SdcardUtil", "getFileSystem[%s] fix[%s] is [%s]", str, strSubstring2, str3);
                return str3;
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList b() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.q7.b():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c() {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.q7.c():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList d() throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.SdcardUtil"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            r4 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            com.tencent.mm.vfs.z6 r6 = new com.tencent.mm.vfs.z6     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r7 = "/proc/mounts"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
        L17:
            java.lang.String r6 = r5.readLine()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            if (r6 == 0) goto L58
            java.lang.String r7 = "\\s+"
            java.lang.String[] r7 = r6.split(r7)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            if (r7 == 0) goto L41
            int r8 = r7.length     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r9 = 3
            if (r8 >= r9) goto L2a
            goto L41
        L2a:
            com.tencent.mm.sdk.platformtools.p7 r6 = new com.tencent.mm.sdk.platformtools.p7     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r6.<init>()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r8 = r7[r3]     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r6.f182425a = r8     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r8 = 1
            r8 = r7[r8]     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r6.f182426b = r8     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r8 = 2
            r7 = r7[r8]     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r6.f182427c = r7     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r2.add(r6)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            goto L17
        L41:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r7.<init>()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            java.lang.String r8 = "splite failed for line: "
            r7.append(r8)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            r7.append(r6)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r4)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7f
            goto L17
        L56:
            r4 = move-exception
            goto L69
        L58:
            r5.close()     // Catch: java.io.IOException -> L5c
            goto L7e
        L5c:
            r4 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r0, r3)
            goto L7e
        L63:
            r2 = move-exception
            goto L81
        L65:
            r5 = move-exception
            r10 = r5
            r5 = r4
            r4 = r10
        L69:
            java.lang.String r6 = "parseProcMounts"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L7f
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r4)     // Catch: java.lang.Throwable -> L7f
            if (r5 == 0) goto L7e
            r5.close()     // Catch: java.io.IOException -> L78
            goto L7e
        L78:
            r4 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r0, r3)
        L7e:
            return r2
        L7f:
            r2 = move-exception
            r4 = r5
        L81:
            if (r4 == 0) goto L8d
            r4.close()     // Catch: java.io.IOException -> L87
            goto L8d
        L87:
            r4 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r0, r3)
        L8d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.q7.d():java.util.ArrayList");
    }

    public static void e(p7 p7Var) {
        try {
            StatFs statFs = new StatFs(p7Var.f182426b);
            p7Var.f182431g = statFs.getBlockSize();
            p7Var.f182430f = statFs.getAvailableBlocks();
            p7Var.f182428d = statFs.getBlockCount();
            p7Var.f182429e = statFs.getFreeBlocks();
        } catch (IllegalArgumentException e16) {
            m2.e("MicroMsg.SdcardUtil", "statFsForStatMountParse", e16);
        }
    }
}
