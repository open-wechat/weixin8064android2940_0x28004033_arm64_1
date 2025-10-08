package com.tencent.mm.plugin.appbrand.appstorage;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes6.dex */
public abstract class k1 {
    public static boolean a(r6 r6Var) {
        if (r6Var == null) {
            throw new NullPointerException("file should not be NULL");
        }
        if (!r6Var.m()) {
            return false;
        }
        try {
            FileStructStat fileStructStat = new FileStructStat();
            if (FileStat.vfsStat(r6Var.o(), fileStructStat) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.FileSystemUtil[ZIP]", "constainsSymLink, path %s, stat.st_mode %d", r6Var.o(), Integer.valueOf(fileStructStat.st_mode));
                return fileStructStat.isSymLink();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileSystemUtil[ZIP]", e16, "", new Object[0]);
        }
        return false;
    }

    public static String b(String str, boolean z16) {
        if (x8.K0(str)) {
            return "";
        }
        String strTrim = str.trim();
        if (!strTrim.startsWith("/")) {
            return "/".concat(strTrim);
        }
        int i16 = 0;
        while (i16 < strTrim.length() && '/' == strTrim.charAt(i16)) {
            i16++;
        }
        return "/" + strTrim.substring(i16);
    }

    public static long c(r6 r6Var) {
        if (r6Var == null) {
            return -1L;
        }
        r6[] r6VarArrE = r6Var.E();
        long jZ = 0;
        if (r6VarArrE == null) {
            return 0L;
        }
        for (r6 r6Var2 : r6VarArrE) {
            jZ += r6Var2.x() ? r6Var2.z() : c(r6Var2);
        }
        return jZ;
    }

    public static ByteBuffer d(r6 r6Var, long j16, long j17) throws IOException {
        if (r6Var == null || !r6Var.m() || !r6Var.x()) {
            return ByteBuffer.allocateDirect(0);
        }
        int iZ = (int) r6Var.z();
        if (iZ >= 0 && (j16 + j17) - 1 <= iZ - 1) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iZ);
            long j18 = iZ;
            if (j17 < 0) {
                j17 = j18;
            }
            try {
                RandomAccessFile randomAccessFileC = w6.C(r6Var.o(), false);
                try {
                    randomAccessFileC.getChannel().read(byteBufferAllocateDirect);
                    byteBufferAllocateDirect.flip();
                    if (j16 == 0 && j17 == j18) {
                        randomAccessFileC.close();
                        return byteBufferAllocateDirect;
                    }
                    int i16 = (int) j17;
                    byte[] bArr = new byte[i16];
                    byteBufferAllocateDirect.position((int) j16);
                    byteBufferAllocateDirect.get(bArr, 0, i16);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    randomAccessFileC.close();
                    return byteBufferWrap;
                } catch (Throwable th6) {
                    try {
                        randomAccessFileC.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileSystemUtil[ZIP]", e16, "readAsDirectByteBuffer", new Object[0]);
                ue.a.a(byteBufferAllocateDirect);
                return ByteBuffer.allocateDirect(0);
            } catch (BufferOverflowException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.FileSystemUtil[ZIP]", "BufferOverflow, file_length %d, byte_allocated %d", Long.valueOf(r6Var.z()), Integer.valueOf(byteBufferAllocateDirect.capacity()));
                ue.a.a(byteBufferAllocateDirect);
                return ByteBuffer.allocateDirect(0);
            }
        }
        return ByteBuffer.allocateDirect(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x00ca, code lost:
    
        com.tencent.mm.sdk.platformtools.x8.v1(r3);
        r9.f443487a = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00d1, code lost:
    
        return com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.appstorage.i1 e(java.lang.String r8, zc1.e0 r9, java.lang.String r10, long r11, long r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.k1.e(java.lang.String, zc1.e0, java.lang.String, long, long):com.tencent.mm.plugin.appbrand.appstorage.i1");
    }

    public static void f(r6 r6Var) {
        if (r6Var != null && r6Var.w() && r6Var.m()) {
            r6[] r6VarArrE = r6Var.E();
            if (r6VarArrE != null) {
                for (r6 r6Var2 : r6VarArrE) {
                    if (r6Var2.w()) {
                        f(r6Var2);
                    }
                    r6Var2.l();
                }
            }
            r6Var.l();
        }
    }

    public static void g(r6 r6Var, t6 t6Var) {
        r6[] r6VarArrF = r6Var.F(t6Var);
        if (r6VarArrF != null) {
            for (r6 r6Var2 : r6VarArrF) {
                if (r6Var2.w()) {
                    g(r6Var2, t6Var);
                }
            }
        }
    }

    public static String h(String str) {
        if (x8.K0(str)) {
            return str;
        }
        int i16 = 0;
        while (i16 < str.length() && '/' == str.charAt(i16)) {
            i16++;
        }
        return str.substring(i16);
    }

    public static String i(String str) {
        if (str != null) {
            str = str.trim();
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i16 = 0;
        while (i16 < str.length() && '/' == str.charAt(i16)) {
            i16++;
        }
        return str.substring(i16);
    }

    public static int j(ZipInputStream zipInputStream, String str) {
        try {
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        x8.v1(zipInputStream);
                        return 0;
                    }
                    String name = nextEntry.getName();
                    if (!name.contains("../") && !name.contains("..\\")) {
                        OutputStream outputStreamI = null;
                        if (nextEntry.isDirectory()) {
                            z7 z7VarA = z7.a(str + "/" + name.substring(0, name.length() - 1));
                            String str2 = z7VarA.f199965f;
                            if (str2 != null) {
                                String strK = e8.k(str2, false, false);
                                if (!str2.equals(strK)) {
                                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                }
                            }
                            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                            if (z2VarO.a()) {
                                z2VarO.f199952a.t(z2VarO.f199953b);
                            }
                        } else {
                            r6 r6Var = new r6(str + "/" + name);
                            r6Var.r().H();
                            r6Var.k();
                            try {
                                try {
                                    outputStreamI = w6.I(r6Var);
                                    while (true) {
                                        int i16 = zipInputStream.read(bArr);
                                        if (i16 == -1) {
                                            break;
                                        }
                                        outputStreamI.write(bArr, 0, i16);
                                        outputStreamI.flush();
                                    }
                                } catch (Exception e16) {
                                    throw e16;
                                }
                            } finally {
                            }
                        }
                    }
                }
            } catch (FileNotFoundException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileSystemUtil[ZIP]", e17, "unzipBytes", new Object[0]);
                x8.v1(zipInputStream);
                return -1;
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileSystemUtil[ZIP]", e18, "unzipBytes", new Object[0]);
                x8.v1(zipInputStream);
                return -2;
            } catch (OutOfMemoryError e19) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.FileSystemUtil[ZIP]", e19, "unzipBytes", new Object[0]);
                x8.v1(zipInputStream);
                return -3;
            }
        } catch (Throwable th6) {
            x8.v1(zipInputStream);
            throw th6;
        }
    }
}
