package com.tencent.mm.vfs;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.tencent.stubs.logger.Log;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes10.dex */
public abstract class w6 {
    public static ParcelFileDescriptor A(z7 z7Var, z2 z2Var, String str) throws FileNotFoundException {
        z2 z2VarO = a3.f199467a.o(z7Var, z2Var);
        if (z2VarO.a()) {
            return z2VarO.f199952a.w(z2VarO.f199953b, str);
        }
        throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
    }

    public static RandomAccessFile B(z7 z7Var, boolean z16) throws FileNotFoundException {
        String strQ = e8.q(z7Var, z16);
        if (strQ != null) {
            return new RandomAccessFile(strQ, z16 ? "rw" : "r");
        }
        throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
    }

    public static RandomAccessFile C(String str, boolean z16) {
        return B(z7.a(str), z16);
    }

    public static InputStream D(r6 r6Var) {
        return E(r6Var.f199852d, r6Var.J());
    }

    public static InputStream E(z7 z7Var, z2 z2Var) {
        z2 z2VarO = a3.f199467a.o(z7Var, z2Var);
        if (z2VarO.a()) {
            return z2VarO.f199952a.a(z2VarO.f199953b);
        }
        throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
    }

    public static InputStream F(String str) {
        if (str == null || str.isEmpty()) {
            throw new FileNotFoundException("path is empty");
        }
        return E(z7.a(str), null);
    }

    public static ReadableByteChannel G(z7 z7Var, z2 z2Var) throws FileNotFoundException {
        z2 z2VarO = a3.f199467a.o(z7Var, z2Var);
        if (z2VarO.a()) {
            return z2VarO.f199952a.u(z2VarO.f199953b);
        }
        throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
    }

    public static ReadableByteChannel H(String str) throws FileNotFoundException {
        if (str == null || str.isEmpty()) {
            throw new FileNotFoundException("path is empty");
        }
        return G(z7.a(str), null);
    }

    public static OutputStream I(r6 r6Var) {
        return J(r6Var.f199852d, r6Var.J(), false);
    }

    public static OutputStream J(z7 z7Var, z2 z2Var, boolean z16) throws FileNotFoundException {
        z2 z2VarO = a3.f199467a.o(z7Var, z2Var);
        if (z2VarO.a()) {
            return z2VarO.f199952a.c(z2VarO.f199953b, z16);
        }
        throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
    }

    public static OutputStream K(String str) {
        return L(str, false);
    }

    public static OutputStream L(String str, boolean z16) throws FileNotFoundException {
        if (str == null || str.isEmpty()) {
            throw new FileNotFoundException("path is empty");
        }
        return J(z7.a(str), null, z16);
    }

    public static WritableByteChannel M(z7 z7Var, z2 z2Var, boolean z16) throws FileNotFoundException {
        z2 z2VarO = a3.f199467a.o(z7Var, z2Var);
        if (z2VarO.a()) {
            return z2VarO.f199952a.h(z2VarO.f199953b, z16);
        }
        throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
    }

    public static String N(String str) throws Throwable {
        StringBuilder sb6 = new StringBuilder();
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(F(str));
                try {
                    char[] cArr = new char[512];
                    while (true) {
                        int i16 = inputStreamReader2.read(cArr);
                        if (i16 == -1) {
                            e8.c(inputStreamReader2);
                            return sb6.toString();
                        }
                        sb6.append(cArr, 0, i16);
                    }
                } catch (IOException e16) {
                    e = e16;
                    inputStreamReader = inputStreamReader2;
                    Log.e("MicroMsg.VFSFileOp", "readFileAsString(\"%s\" failed: %s", str, e.getMessage());
                    throw e;
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader = inputStreamReader2;
                    e8.c(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static byte[] O(String str, int i16, int i17) throws Throwable {
        InputStream inputStreamF;
        Closeable closeable = null;
        if (str == null) {
            return null;
        }
        ?? r16 = (i17 < 0 || i17 > 8388608) ? 4096 : i17;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(r16);
        try {
            try {
                inputStreamF = F(str);
                for (long jSkip = i16; jSkip > 0; jSkip -= inputStreamF.skip(jSkip)) {
                    try {
                    } catch (IOException e16) {
                        e = e16;
                        Log.w("MicroMsg.VFSFileOp", "readFromFile failed: " + str + ", " + e.getMessage());
                        e8.c(inputStreamF);
                        return null;
                    }
                }
                byte[] bArr = new byte[1024];
                if (i17 < 0) {
                    i17 = Integer.MAX_VALUE;
                }
                while (true) {
                    int i18 = inputStreamF.read(bArr, 0, Math.min(i17, 1024));
                    if (i18 == -1 || i17 <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i18);
                    i17 -= i18;
                }
                e8.c(inputStreamF);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                int length = byteArray.length;
                return byteArray;
            } catch (IOException e17) {
                e = e17;
                inputStreamF = null;
            } catch (Throwable th6) {
                th = th6;
                e8.c(closeable);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            closeable = r16;
            e8.c(closeable);
            throw th;
        }
    }

    public static boolean P(z2 z2Var, z2 z2Var2, boolean z16) {
        if (!z2Var.a() || !z2Var2.a()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        String str = z2Var.f199953b;
        int length = str.length();
        Iterable iterableO = e8.o(z2Var.f199952a, str, false, !z16 ? null : new v6(length, z2Var2, hashSet));
        if (iterableO == null) {
            return false;
        }
        q2 q2Var = z2Var2.f199952a;
        String str2 = z2Var2.f199953b;
        q2Var.t(str2);
        hashSet.add(str2);
        Iterator it = ((j65.b) iterableO).iterator();
        while (it.hasNext()) {
            x1 x1Var = (x1) it.next();
            String strSubstring = x1Var.f199917a.substring(length);
            if (!strSubstring.startsWith("/")) {
                strSubstring = "/".concat(strSubstring);
            }
            String str3 = str2 + strSubstring;
            if (!x1Var.f199922f) {
                int iLastIndexOf = str3.lastIndexOf(47);
                if (iLastIndexOf > 0) {
                    String strSubstring2 = str3.substring(0, iLastIndexOf);
                    if (hashSet.add(strSubstring2)) {
                        q2Var.t(strSubstring2);
                    }
                }
                String str4 = x1Var.f199917a;
                q2 q2Var2 = x1Var.f199923g;
                if (z16) {
                    try {
                        if (!q2Var.v(str3, q2Var2, str4)) {
                            q2Var.i(str3, q2Var2, str4, false);
                            x1Var.a();
                        }
                    } catch (IOException e16) {
                        StringBuilder sb6 = new StringBuilder("Failed to ");
                        sb6.append(z16 ? "move" : "copy");
                        sb6.append(" files.");
                        Log.w("MicroMsg.VFSFileOp", e16, sb6.toString());
                        return false;
                    }
                } else {
                    q2Var.i(str3, q2Var2, str4, false);
                }
            } else if (hashSet.add(str3)) {
                q2Var.t(str3);
            }
        }
        return true;
    }

    public static boolean Q(String str, String str2, String str3) {
        return y(str + str2, str + str3, true);
    }

    public static int R(String str, String str2) throws Throwable {
        ZipInputStream zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(F(str));
                try {
                    HashSet hashSet = new HashSet();
                    byte[] bArr = new byte[4096];
                    while (true) {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry == null) {
                            e8.c(zipInputStream2);
                            return 0;
                        }
                        String name = nextEntry.getName();
                        if (!name.contains("../") && !name.contains("..\\")) {
                            if (nextEntry.isDirectory()) {
                                String strSubstring = name.substring(0, name.length() - 1);
                                if (hashSet.add(strSubstring)) {
                                    z7 z7VarA = z7.a(str2 + "/" + strSubstring);
                                    String str3 = z7VarA.f199965f;
                                    if (str3 != null) {
                                        String strK = e8.k(str3, false, false);
                                        if (!str3.equals(strK)) {
                                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                        }
                                    }
                                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                                    if (z2VarO.a()) {
                                        z2VarO.f199952a.t(z2VarO.f199953b);
                                    }
                                }
                            } else {
                                z7 z7VarA2 = z7.a(str2 + "/" + name);
                                String str4 = z7VarA2.f199965f;
                                if (str4 != null) {
                                    String strK2 = e8.k(str4, false, false);
                                    if (!str4.equals(strK2)) {
                                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                                    }
                                }
                                String strH = e8.h(name);
                                if (strH != null && hashSet.add(strH)) {
                                    z7 z7VarA3 = z7.a(str2 + "/" + strH);
                                    String str5 = z7VarA3.f199965f;
                                    if (str5 != null) {
                                        String strK3 = e8.k(str5, false, false);
                                        if (!str5.equals(strK3)) {
                                            z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                                        }
                                    }
                                    z2 z2VarO2 = a3.f199467a.o(z7VarA3, null);
                                    if (z2VarO2.a()) {
                                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                                    }
                                }
                                OutputStream outputStreamJ = J(z7VarA2, a3.f199467a.o(z7VarA2, null), false);
                                while (true) {
                                    int i16 = zipInputStream2.read(bArr);
                                    if (i16 == -1) {
                                        break;
                                    }
                                    outputStreamJ.write(bArr, 0, i16);
                                }
                                outputStreamJ.close();
                            }
                        }
                    }
                } catch (FileNotFoundException e16) {
                    e = e16;
                    zipInputStream = zipInputStream2;
                    Log.w("MicroMsg.VFSFileOp", e, "");
                    e8.c(zipInputStream);
                    return -1;
                } catch (IOException e17) {
                    e = e17;
                    zipInputStream = zipInputStream2;
                    Log.w("MicroMsg.VFSFileOp", e, "");
                    e8.c(zipInputStream);
                    return -2;
                } catch (Throwable th6) {
                    th = th6;
                    zipInputStream = zipInputStream2;
                    e8.c(zipInputStream);
                    throw th;
                }
            } catch (FileNotFoundException e18) {
                e = e18;
            } catch (IOException e19) {
                e = e19;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static int S(String str, byte[] bArr) {
        return T(str, bArr, 0, bArr.length);
    }

    public static int T(String str, byte[] bArr, int i16, int i17) {
        if (bArr == null) {
            return -2;
        }
        if (bArr.length < i16 + i17) {
            return -3;
        }
        OutputStream outputStreamL = null;
        try {
            try {
                outputStreamL = L(str, false);
                outputStreamL.write(bArr, i16, i17);
                return 0;
            } catch (IOException e16) {
                Log.e("MicroMsg.VFSFileOp", "writeFile '%s' Failed: %s", str, e16.getMessage());
                e8.c(outputStreamL);
                return -1;
            }
        } finally {
            e8.c(outputStreamL);
        }
    }

    public static boolean U(String str, String str2) throws Throwable {
        ZipOutputStream zipOutputStream;
        x1 x1VarM;
        int length;
        Iterable<x1> iterableN;
        if (str == null || str.isEmpty()) {
            return false;
        }
        List listSingletonList = Collections.singletonList(str);
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        v(s(str2));
        byte[] bArr = new byte[4096];
        InputStream inputStream = null;
        try {
            try {
                zipOutputStream = new ZipOutputStream(L(str2, false));
                try {
                    Iterator it = listSingletonList.iterator();
                    while (it.hasNext()) {
                        z2 z2VarO = a3.f199467a.o(z7.a((String) it.next()), null);
                        boolean zA = z2VarO.a();
                        q2 q2Var = z2VarO.f199952a;
                        String str3 = z2VarO.f199953b;
                        if (zA && (x1VarM = q2Var.m(str3)) != null) {
                            if (x1VarM.f199922f) {
                                length = str3.length() + (1 ^ str3.endsWith("/"));
                                iterableN = e8.n(q2Var, str3);
                                if (iterableN == null) {
                                }
                            } else {
                                int iLastIndexOf = str3.lastIndexOf(47) + 1;
                                List listSingletonList2 = Collections.singletonList(x1VarM);
                                length = iLastIndexOf;
                                iterableN = listSingletonList2;
                            }
                            for (x1 x1Var : iterableN) {
                                boolean z16 = x1Var.f199922f;
                                String str4 = x1Var.f199917a;
                                if (!z16) {
                                    String strSubstring = str4.length() < length ? x1Var.f199918b : str4.substring(length);
                                    InputStream inputStreamA = x1Var.f199923g.a(str4);
                                    try {
                                        zipOutputStream.putNextEntry(new ZipEntry(strSubstring));
                                        while (true) {
                                            int i16 = inputStreamA.read(bArr);
                                            if (i16 < 0) {
                                                break;
                                            }
                                            zipOutputStream.write(bArr, 0, i16);
                                        }
                                        inputStreamA.close();
                                        zipOutputStream.closeEntry();
                                    } catch (IOException e16) {
                                        e = e16;
                                        inputStream = inputStreamA;
                                        Log.w("MicroMsg.VFSFileOp", e, "Failed to write ZipFile");
                                        e8.c(inputStream);
                                        e8.c(zipOutputStream);
                                        return false;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        inputStream = inputStreamA;
                                        e8.c(inputStream);
                                        e8.c(zipOutputStream);
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                    e8.c(zipOutputStream);
                    return true;
                } catch (IOException e17) {
                    e = e17;
                }
            } catch (IOException e18) {
                e = e18;
                zipOutputStream = null;
            } catch (Throwable th7) {
                th = th7;
                zipOutputStream = null;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public static int a(String str, byte[] bArr) {
        int length = bArr.length;
        if (bArr.length == 0 || bArr.length < 0 + length) {
            return -2;
        }
        OutputStream outputStreamL = null;
        try {
            try {
                outputStreamL = L(str, true);
                outputStreamL.write(bArr, 0, length);
                return 0;
            } catch (Exception e16) {
                Log.w("MicroMsg.VFSFileOp", e16, "");
                Log.w("MicroMsg.VFSFileOp", "file op appendToFile e type:%s, e msg:%s, fileName:%s, buf len:%d, bufOffset:%d, writeLen:%d", e16.getClass().getSimpleName(), e16.getMessage(), str, Integer.valueOf(bArr.length), 0, Integer.valueOf(length));
                e8.c(outputStreamL);
                return -1;
            }
        } finally {
            e8.c(outputStreamL);
        }
    }

    public static boolean b(String str, String str2) {
        z7 z7VarA = z7.a(str);
        b3 b3Var = a3.f199467a;
        return P(b3Var.o(z7VarA, null), b3Var.o(z7.a(str2), null), false);
    }

    public static long c(String str, String str2) {
        return d(str, str2, false);
    }

    public static long d(String str, String str2, boolean z16) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str.equals(str2)) {
            return -1L;
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7.a(str), null);
        z2 z2VarO2 = b3Var.o(z7.a(str2), null);
        if (z2VarO.a() && z2VarO2.a()) {
            try {
                return z2VarO2.f199952a.i(z2VarO2.f199953b, z2VarO.f199952a, z2VarO.f199953b, z16);
            } catch (IOException e16) {
                Log.w("MicroMsg.VFSFileOp", "Failed to copy file " + str + " -> " + str2 + ": " + e16.getMessage());
            }
        }
        return -1L;
    }

    public static boolean e(String str) {
        try {
            r6 r6Var = new r6(z7.a(str));
            if (!r6Var.m()) {
                if (!r6Var.k()) {
                    return false;
                }
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean f(String str) {
        return g(str, true);
    }

    public static boolean g(String str, boolean z16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.d(z2VarO.f199953b, z16);
        }
        return false;
    }

    public static boolean h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b);
    }

    public static String i(String str, boolean z16) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return e8.q(z7.a(str), z16);
    }

    public static Uri j(r6 r6Var, String str) {
        z7 z7Var = r6Var.f199852d;
        z7 z7VarD = a3.f199467a.d(z7Var);
        if (z7VarD == null) {
            Log.w("MicroMsg.VFSFileOp", "Cannot get URI for export: " + z7Var);
            return null;
        }
        Uri uriVfsUriToContentUri = VFSFileProvider.vfsUriToContentUri(z7VarD, str);
        if (uriVfsUriToContentUri == null) {
            Log.w("MicroMsg.VFSFileOp", "Cannot convert export URI to content URI: " + z7VarD);
        }
        return uriVfsUriToContentUri;
    }

    public static boolean k(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public static long l(String str) {
        x1 x1VarM;
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            return x1VarM.f199919c;
        }
        return 0L;
    }

    public static long m(String str) {
        x1 x1VarM;
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            return x1VarM.f199921e;
        }
        return 0L;
    }

    public static x1 n(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.m(z2VarO.f199953b);
        }
        return null;
    }

    public static String o(String str) {
        if (str != null && str.length() > 0) {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            int iLastIndexOf2 = strSubstring.lastIndexOf(46);
            if (iLastIndexOf2 > 0 && iLastIndexOf2 != strSubstring.length() - 1) {
                return strSubstring.substring(iLastIndexOf2 + 1);
            }
        }
        return "";
    }

    public static byte[] p(String str) throws Throwable {
        Throwable th6;
        InputStream inputStreamF;
        if (str == null) {
            return null;
        }
        try {
            inputStreamF = F(str);
        } catch (Exception unused) {
            inputStreamF = null;
        } catch (Throwable th7) {
            th6 = th7;
            inputStreamF = null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[2048];
            while (true) {
                int i16 = inputStreamF.read(bArr);
                if (i16 < 0) {
                    byte[] bArrDigest = messageDigest.digest();
                    e8.c(inputStreamF);
                    return bArrDigest;
                }
                messageDigest.update(bArr, 0, i16);
            }
        } catch (Exception unused2) {
            e8.c(inputStreamF);
            return null;
        } catch (Throwable th8) {
            th6 = th8;
            e8.c(inputStreamF);
            throw th6;
        }
    }

    public static String q(String str) throws Throwable {
        byte[] bArrP = p(str);
        if (bArrP == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(32);
        for (byte b16 : bArrP) {
            sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
        }
        return sb6.toString();
    }

    public static String r(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        int iLastIndexOf2 = strSubstring.lastIndexOf(46);
        return iLastIndexOf2 < 0 ? str : iLastIndexOf2 == 0 ? "" : strSubstring.substring(0, iLastIndexOf2);
    }

    public static String s(String str) {
        return new r6(z7.a(str)).n().q();
    }

    public static Iterable t(String str, boolean z16) {
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (!z2VarO.a()) {
            return null;
        }
        String str2 = z2VarO.f199953b;
        q2 q2Var = z2VarO.f199952a;
        return z16 ? e8.n(q2Var, str2) : q2Var.list(str2);
    }

    public static void u(String str) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        z2 z2VarO = a3.f199467a.o(z7.a(str), null);
        if (z2VarO.a()) {
            q2 q2Var = z2VarO.f199952a;
            if ((q2Var.p() & 2) == 0) {
                return;
            }
            String str2 = z2VarO.f199953b;
            if (q2Var.z(str2, true) == null) {
                return;
            }
            try {
                q2Var.c(str2 + "/.nomedia", false).close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean v(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        r6 r6Var = new r6(z7.a(str));
        return r6Var.H() || r6Var.w();
    }

    public static boolean w(String str, String str2) {
        z7 z7VarA = z7.a(str);
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        z2 z2VarO2 = b3Var.o(z7.a(str2), null);
        if (!z2VarO.a() || !z2VarO2.a() || z2VarO.equals(z2VarO2)) {
            return false;
        }
        try {
            if (z2VarO2.f199952a.v(z2VarO2.f199953b, z2VarO.f199952a, z2VarO.f199953b)) {
                return true;
            }
            if (P(z2VarO, z2VarO2, true)) {
                return g(str, false);
            }
            return false;
        } catch (IOException e16) {
            Log.e("MicroMsg.VFSFileOp", "Cannot move dir: " + str + " -> " + str2, e16);
            return false;
        }
    }

    public static boolean x(String str, String str2) {
        return y(str, str2, true);
    }

    public static boolean y(String str, String str2, boolean z16) {
        if (str != null && str2 != null && str.length() != 0 && str2.length() != 0) {
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7.a(str), null);
            z2 z2VarO2 = b3Var.o(z7.a(str2), null);
            boolean zA = z2VarO.a();
            String str3 = z2VarO.f199953b;
            q2 q2Var = z2VarO.f199952a;
            if (zA) {
                boolean zA2 = z2VarO2.a();
                String str4 = z2VarO2.f199953b;
                q2 q2Var2 = z2VarO2.f199952a;
                if (zA2) {
                    try {
                        boolean zV = q2Var2.v(str4, q2Var, str3);
                        if (!zV && z16) {
                            zV = q2Var2.i(str4, q2Var, str3, false) >= 0;
                            if (zV) {
                                q2Var.e(str3);
                            }
                        }
                        return zV;
                    } catch (IOException e16) {
                        Log.w("MicroMsg.VFSFileOp", "Failed to move file " + str + " -> " + str2 + ": " + e16.getMessage());
                    }
                }
            }
        }
        return false;
    }

    public static ParcelFileDescriptor z(Uri uri, String str) {
        return A(new z7(uri), null, str);
    }
}
