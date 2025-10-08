package com.tencent.mm.sandbox.monitor;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public abstract class o {
    /* JADX WARN: Removed duplicated region for block: B:99:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.lang.String r11, byte[] r12) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "file op appendToFile close e type:%s, e msg:%s, fileName:%s, buf len:%d"
            java.lang.String r1 = ""
            java.lang.String r2 = "MicroMsg.CrashFileOperatioin"
            if (r12 == 0) goto Lba
            int r3 = r12.length
            if (r3 != 0) goto Ld
            goto Lba
        Ld:
            r3 = 1
            r4 = 0
            r5 = 0
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            r6.<init>(r11, r3)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            int r5 = r12.length     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r6.write(r12, r4, r5)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r6.close()     // Catch: java.io.IOException -> L1d
            goto L3b
        L1d:
            r3 = move-exception
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r3, r1, r5)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = r3.getMessage()
            int r12 = r12.length
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[]{r1, r3, r11, r12}
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r11)
        L3b:
            return r4
        L3c:
            r3 = move-exception
            r5 = r6
            goto L95
        L3f:
            r5 = move-exception
            goto L47
        L41:
            r3 = move-exception
            goto L95
        L43:
            r6 = move-exception
            r10 = r6
            r6 = r5
            r5 = r10
        L47:
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L3c
            com.tencent.mm.sdk.platformtools.m2.n(r2, r5, r1, r7)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r7 = "file op appendToFile e type:%s, e msg:%s, fileName:%s, buf len:%d"
            r8 = 4
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L3c
            java.lang.Class r9 = r5.getClass()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = r9.getSimpleName()     // Catch: java.lang.Throwable -> L3c
            r8[r4] = r9     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L3c
            r8[r3] = r5     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            r8[r3] = r11     // Catch: java.lang.Throwable -> L3c
            int r3 = r12.length     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L3c
            r5 = 3
            r8[r5] = r3     // Catch: java.lang.Throwable -> L3c
            com.tencent.mm.sdk.platformtools.m2.s(r2, r7, r8)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L93
            r6.close()     // Catch: java.io.IOException -> L75
            goto L93
        L75:
            r3 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r3, r1, r4)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = r3.getMessage()
            int r12 = r12.length
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[]{r1, r3, r11, r12}
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r11)
        L93:
            r11 = -1
            return r11
        L95:
            if (r5 == 0) goto Lb9
            r5.close()     // Catch: java.io.IOException -> L9b
            goto Lb9
        L9b:
            r5 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r5, r1, r4)
            java.lang.Class r1 = r5.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r4 = r5.getMessage()
            int r12 = r12.length
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[]{r1, r4, r11, r12}
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r11)
        Lb9:
            throw r3
        Lba:
            r11 = -2
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sandbox.monitor.o.a(java.lang.String, byte[]):int");
    }

    public static boolean b(String str) {
        if (str != null && !str.isEmpty()) {
            File file = new File(str);
            if (file.exists()) {
                return file.delete();
            }
        }
        return true;
    }

    public static final boolean c(String str) {
        return str != null && new File(str).exists();
    }

    public static String d(String str) throws Throwable {
        FileInputStream fileInputStream;
        long length;
        FileInputStream fileInputStream2 = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            length = 102400;
        } catch (Exception unused) {
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            if (length > file.length()) {
                length = file.length();
            }
            String strC = rj.k.c(fileInputStream, (int) length);
            fileInputStream.close();
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return strC;
        } catch (Exception unused3) {
            if (fileInputStream == null) {
                return null;
            }
            try {
                fileInputStream.close();
                return null;
            } catch (IOException unused4) {
                return null;
            }
        } catch (Throwable th7) {
            fileInputStream2 = fileInputStream;
            th = th7;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public static int e(String str) {
        if (str == null) {
            return 0;
        }
        File file = new File(str);
        if (file.exists()) {
            return (int) file.length();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.RandomAccessFile] */
    public static byte[] f(String str, int i16, int i17) throws Throwable {
        byte[] bArr;
        ?? randomAccessFile;
        Throwable th6;
        String simpleName = "";
        byte[] bArr2 = null;
        bArr2 = null;
        RandomAccessFile randomAccessFile2 = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        int length = i17;
        if (i17 == -1) {
            length = (int) file.length();
        }
        if (i16 < 0 || length <= 0) {
            return null;
        }
        int i18 = i16 + length;
        int length2 = length;
        if (i18 > ((int) file.length())) {
            length2 = ((int) file.length()) - i16;
        }
        int i19 = 0;
        i19 = 0;
        i19 = 0;
        i = 0;
        int i26 = 0;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "r");
                try {
                    bArr2 = new byte[length2];
                    randomAccessFile.seek(i16);
                    randomAccessFile.readFully(bArr2);
                    try {
                        randomAccessFile.close();
                        str = str;
                        i16 = i16;
                        length2 = length2;
                    } catch (IOException e16) {
                        m2.n("MicroMsg.CrashFileOperatioin", e16, "", new Object[0]);
                        simpleName = e16.getClass().getSimpleName();
                        ?? message = e16.getMessage();
                        ?? ValueOf = Integer.valueOf(i16);
                        ?? ValueOf2 = Integer.valueOf(length2);
                        ?? r112 = {simpleName, message, str, ValueOf, ValueOf2};
                        m2.s("MicroMsg.CrashFileOperatioin", "file op readFromFileV2 close e type:%s, e msg:%s, fileName:%s, offset:%d, maxLen:%d", r112);
                        i19 = message;
                        str = r112;
                        i16 = ValueOf;
                        length2 = ValueOf2;
                    }
                } catch (Exception e17) {
                    e = e17;
                    bArr = bArr2;
                    randomAccessFile2 = randomAccessFile;
                    m2.n("MicroMsg.CrashFileOperatioin", e, "", new Object[0]);
                    m2.s("MicroMsg.CrashFileOperatioin", "file op readFromFileV2 e type:%s, e msg:%s, fileName:%s, offset:%d, maxLen:%d", e.getClass().getSimpleName(), e.getMessage(), str, Integer.valueOf(i16), Integer.valueOf(length2));
                    String str2 = str;
                    int i27 = i16;
                    int i28 = length2;
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                            str2 = str;
                            i27 = i16;
                            i28 = length2;
                        } catch (IOException e18) {
                            ?? r46 = new Object[0];
                            m2.n("MicroMsg.CrashFileOperatioin", e18, "", r46);
                            simpleName = e18.getClass().getSimpleName();
                            String message2 = e18.getMessage();
                            ?? ValueOf3 = Integer.valueOf(i16);
                            ?? ValueOf4 = Integer.valueOf(length2);
                            ?? r113 = {simpleName, message2, str, ValueOf3, ValueOf4};
                            m2.s("MicroMsg.CrashFileOperatioin", "file op readFromFileV2 close e type:%s, e msg:%s, fileName:%s, offset:%d, maxLen:%d", r113);
                            i26 = r46;
                            str2 = r113;
                            i27 = ValueOf3;
                            i28 = ValueOf4;
                        }
                    }
                    bArr2 = bArr;
                    i19 = i26;
                    str = str2;
                    i16 = i27;
                    length2 = i28;
                    return bArr2;
                } catch (Throwable th7) {
                    th6 = th7;
                    if (randomAccessFile != 0) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e19) {
                            m2.n("MicroMsg.CrashFileOperatioin", e19, simpleName, new Object[i19]);
                            m2.s("MicroMsg.CrashFileOperatioin", "file op readFromFileV2 close e type:%s, e msg:%s, fileName:%s, offset:%d, maxLen:%d", e19.getClass().getSimpleName(), e19.getMessage(), str, Integer.valueOf(i16), Integer.valueOf(length2));
                        }
                    }
                    throw th6;
                }
            } catch (Exception e26) {
                e = e26;
                bArr = null;
            }
            return bArr2;
        } catch (Throwable th8) {
            randomAccessFile = bArr2;
            th6 = th8;
        }
    }
}
