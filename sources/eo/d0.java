package eo;

import android.content.Context;
import android.net.LocalServerSocket;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes10.dex */
public abstract class d0 {

    /* renamed from: a */
    public static final Set f222277a = new TreeSet();

    /* renamed from: b */
    public static final List f222278b = new ArrayList();

    /* renamed from: c */
    public static final Map f222279c = new HashMap(64);

    /* renamed from: d */
    public static final y f222280d = new y("load-lib-spin");

    /* renamed from: e */
    public static final Pattern f222281e = Pattern.compile("lib([^\\s/]+?)\\.so");

    /* renamed from: f */
    public static final Method[] f222282f = {null};

    /* renamed from: g */
    public static final Boolean[] f222283g = {null};

    /* renamed from: h */
    public static final String[] f222284h = {null};

    /* renamed from: i */
    public static final ThreadLocal f222285i = new ThreadLocal();

    /* renamed from: j */
    public static final ThreadLocal f222286j = new ThreadLocal();

    public static void a(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        List list = f222278b;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.expansions.f0) ((c0) it.next())).getClass();
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            throw unsatisfiedLinkError;
        }
    }

    public static void b(String str, String str2, ClassLoader classLoader) {
        List list = f222278b;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((c0) it.next()).getClass();
            }
        }
    }

    public static void c(String str) {
        Set set = f222277a;
        synchronized (set) {
            ((TreeSet) set).add(str);
            s(2, "MicroMsg.LoadLibrary", "[+] Prior library search path '%s' added.", str);
        }
    }

    public static boolean d(String str) {
        boolean z16;
        Map map = f222279c;
        boolean[] zArr = (boolean[]) ((HashMap) map).get(str);
        if (zArr == null) {
            synchronized (map) {
                zArr = (boolean[]) ((HashMap) map).get(str);
                if (zArr == null) {
                    return false;
                }
            }
        }
        synchronized (zArr) {
            z16 = zArr[0];
        }
        return z16;
    }

    public static void e(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Closeable) {
                ((Closeable) obj).close();
                return;
            }
            if (obj instanceof AutoCloseable) {
                ((AutoCloseable) obj).close();
            } else if (obj instanceof ZipFile) {
                ((ZipFile) obj).close();
            } else {
                if (!(obj instanceof LocalServerSocket)) {
                    throw new IllegalStateException(obj.getClass().getName().concat(" is not closeable."));
                }
                ((LocalServerSocket) obj).close();
            }
        } catch (IllegalStateException e16) {
            throw e16;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.BufferedInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.io.BufferedOutputStream, java.io.OutputStream, java.lang.Object] */
    public static void f(Context context, String str, File file) throws Throwable {
        ZipFile zipFile;
        BufferedInputStream bufferedInputStream;
        ?? bufferedOutputStream;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(context.getApplicationInfo().sourceDir);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            String strL = l(context, str);
            if (strL == null) {
                throw new FileNotFoundException("Cannot find " + str + " in apk with best ABI.");
            }
            ZipEntry entry = zipFile.getEntry(strL);
            File file2 = new File(file, str);
            if (file2.isDirectory()) {
                s(3, "MicroMsg.LoadLibrary", "[!] Path %s is a directory, remove it first.", file2.getAbsolutePath());
                file2.delete();
            } else if (file2.canRead()) {
                long crc = entry.getCrc();
                CRC32 crc32 = new CRC32();
                byte[] bArr = new byte[4096];
                try {
                    ?? bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                    while (true) {
                        try {
                            int i16 = bufferedInputStream2.read(bArr);
                            if (i16 <= 0) {
                                break;
                            } else {
                                crc32.update(bArr, 0, i16);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            zipFile2 = bufferedInputStream2;
                            e(zipFile2);
                            throw th;
                        }
                    }
                    long value = crc32.getValue();
                    e(bufferedInputStream2);
                    if (value == crc) {
                        s(3, "MicroMsg.LoadLibrary", "[!] CRC check of [%s] in recovery dir was passed, skip extracting.", str);
                        e(zipFile);
                        return;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            File file3 = new File(file2.getAbsolutePath() + ".tmp");
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3));
                try {
                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(entry));
                } catch (Throwable th9) {
                    th = th9;
                    bufferedInputStream = null;
                }
            } catch (Throwable th10) {
                th = th10;
                bufferedInputStream = null;
            }
            try {
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i17 = bufferedInputStream.read(bArr2);
                    if (i17 <= 0) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr2, 0, i17);
                    }
                }
                e(bufferedOutputStream);
                e(bufferedInputStream);
                if (file3.renameTo(file2)) {
                    e(zipFile);
                    return;
                }
                throw new IOException("Cannot rename " + file3.getAbsolutePath() + " to " + file2.getAbsolutePath());
            } catch (Throwable th11) {
                th = th11;
                zipFile2 = bufferedOutputStream;
                try {
                    file3.delete();
                    throw th;
                } catch (Throwable th12) {
                    e(zipFile2);
                    e(bufferedInputStream);
                    throw th12;
                }
            }
        } catch (Throwable th13) {
            th = th13;
            zipFile2 = zipFile;
            e(zipFile2);
            throw th;
        }
    }

    public static String g(String str) {
        return h(str, b0.a());
    }

    public static String h(String str, b0 b0Var) {
        String strJ = j(str);
        if (strJ != null) {
            String strD = b0Var.d(strJ);
            s(2, "MicroMsg.LoadLibrary", "[+] Found library [%s] at %s.", str, strD);
            return strD;
        }
        String strI = i(str, d0.class.getClassLoader());
        if (strI != null) {
            String strD2 = b0Var.d(strI);
            s(2, "MicroMsg.LoadLibrary", "[+] Found library [%s] at %s.", str, strD2);
            return strD2;
        }
        String strK = k(a3.f181960a, str);
        if (strK == null) {
            s(4, "MicroMsg.LoadLibrary", "[-] Fail to find library [%s].", strK);
            return null;
        }
        String strD3 = b0Var.d(strK);
        s(2, "MicroMsg.LoadLibrary", "[+] Found library [%s] at %s.", str, strD3);
        return strD3;
    }

    public static String i(String str, ClassLoader classLoader) {
        Method[] methodArr = f222282f;
        Method declaredMethod = methodArr[0];
        if (declaredMethod == null) {
            synchronized (methodArr) {
                declaredMethod = methodArr[0];
                if (declaredMethod == null) {
                    try {
                        declaredMethod = ClassLoader.class.getDeclaredMethod("findLibrary", String.class);
                        declaredMethod.setAccessible(true);
                        methodArr[0] = declaredMethod;
                    } catch (Throwable th6) {
                        t("MicroMsg.LoadLibrary", th6, "[-] Fail to reflect findLibrary method: " + classLoader, new Object[0]);
                        return null;
                    }
                }
            }
        }
        try {
            return (String) declaredMethod.invoke(classLoader, str);
        } catch (Throwable th7) {
            t("MicroMsg.LoadLibrary", th7, "[-] Fail to find library in classloader: " + classLoader, new Object[0]);
            return null;
        }
    }

    public static String j(String str) {
        ArrayList arrayList;
        String strM = m(str);
        Set set = f222277a;
        synchronized (set) {
            arrayList = new ArrayList(set);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file = new File((String) it.next(), strM);
            if (!file.isDirectory() && file.canRead()) {
                return file.getAbsolutePath();
            }
        }
        return null;
    }

    public static String k(Context context, String str) {
        y yVar = f222280d;
        synchronized (yVar) {
            try {
                yVar.a();
                File file = new File(context.getDir("recovery_lib", 0), m(str));
                if (file.isDirectory() || !file.canRead()) {
                    yVar.b();
                    return null;
                }
                String absolutePath = file.getAbsolutePath();
                yVar.b();
                return absolutePath;
            } catch (Throwable th6) {
                f222280d.b();
                throw th6;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String l(Context context, String str) {
        String str2;
        boolean zBooleanValue;
        String[] strArr = f222284h;
        synchronized (strArr) {
            String str3 = strArr[0];
            if (str3 == null) {
                Boolean[] boolArr = f222283g;
                synchronized (boolArr) {
                    Boolean boolValueOf = boolArr[0];
                    if (boolValueOf == null) {
                        boolValueOf = Boolean.valueOf(Process.is64Bit());
                        boolArr[0] = boolValueOf;
                    }
                    zBooleanValue = boolValueOf.booleanValue();
                }
                String[] strArr2 = zBooleanValue ? Build.SUPPORTED_64_BIT_ABIS : Build.SUPPORTED_32_BIT_ABIS;
                str2 = null;
                try {
                    try {
                        ZipFile zipFile = new ZipFile(context.getApplicationInfo().sourceDir);
                        try {
                            int length = strArr2.length;
                            int i16 = 0;
                            String str4 = null;
                            while (true) {
                                if (i16 >= length) {
                                    break;
                                }
                                String str5 = strArr2[i16];
                                String str6 = "lib/" + str5 + "/" + str;
                                if (zipFile.getEntry(str6) != null) {
                                    str3 = str5;
                                    str4 = str6;
                                    break;
                                }
                                i16++;
                                str4 = str6;
                            }
                            if (str3 == null) {
                                s(4, "MicroMsg.LoadLibrary", "[-] ", new Object[0]);
                            } else {
                                str2 = str4;
                            }
                            e(zipFile);
                            f222284h[0] = str3;
                        } catch (IOException e16) {
                            e = e16;
                            throw new IllegalStateException(e);
                        } catch (Throwable th6) {
                            th = th6;
                            str2 = zipFile;
                            e(str2);
                            throw th;
                        }
                    } catch (IOException e17) {
                        e = e17;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } else {
                str2 = "lib/" + str3 + "/" + str;
            }
        }
        return str2;
    }

    public static String m(String str) {
        return ShareConstants.SO_PATH + str + ".so";
    }

    public static void n(String str) {
        r(str, b0.a());
    }

    public static void o(String str) {
        r(str, b0.f222274a);
    }

    public static void p(String str, ClassLoader classLoader, b0 b0Var) {
        String strGroup;
        y yVar = f222280d;
        synchronized (yVar) {
            try {
                try {
                    try {
                        yVar.a();
                        Context context = a3.f181960a;
                        f(context, m(str), context.getDir("recovery_lib", 0));
                        String strK = k(a3.f181960a, str);
                        if (strK == null) {
                            throw new UnsatisfiedLinkError("Cannot find [" + str + "] in recovery dir.");
                        }
                        try {
                            s(2, "MicroMsg.LoadLibrary", "[+] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strK), strK);
                            b(str, strK, classLoader);
                        } catch (UnsatisfiedLinkError unused) {
                            try {
                                Thread.sleep(5L);
                            } catch (Throwable unused2) {
                            }
                            try {
                                s(2, "MicroMsg.LoadLibrary", "[+] [RE] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strK), strK);
                                b(str, strK, classLoader);
                            } catch (UnsatisfiedLinkError e16) {
                                t("MicroMsg.LoadLibrary", e16, "[-] [RE] Failure, try to recovery depend lib recursively.", new Object[0]);
                                String message = e16.getMessage();
                                if (!TextUtils.isEmpty(message)) {
                                    Matcher matcher = f222281e.matcher(message);
                                    if (matcher.find()) {
                                        strGroup = matcher.group(1);
                                        if (TextUtils.isEmpty(strGroup)) {
                                        }
                                        if (strGroup != null || strGroup.equals(str)) {
                                            throw e16;
                                        }
                                        p(strGroup, classLoader, b0Var);
                                        s(2, "MicroMsg.LoadLibrary", "[+] [RE] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strK), strK);
                                        b(str, strK, classLoader);
                                    }
                                }
                                strGroup = null;
                                if (strGroup != null) {
                                }
                                throw e16;
                            }
                        }
                        f222280d.b();
                    } catch (UnsatisfiedLinkError e17) {
                        a(str, e17);
                        throw null;
                    }
                } catch (Throwable th6) {
                    UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("original crash: " + th6.getClass().getName() + ":" + th6.getMessage());
                    unsatisfiedLinkError.setStackTrace(th6.getStackTrace());
                    a(str, unsatisfiedLinkError);
                    throw null;
                }
            } catch (Throwable th7) {
                f222280d.b();
                throw th7;
            }
        }
    }

    public static void q(String str, ClassLoader classLoader, b0 b0Var) {
        String strJ = j(str);
        if (strJ != null) {
            try {
                s(2, "MicroMsg.LoadLibrary", "[+] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strJ), strJ);
                b(str, strJ, classLoader);
                return;
            } catch (UnsatisfiedLinkError e16) {
                try {
                    Thread.sleep(50L);
                } catch (Throwable unused) {
                }
                try {
                    s(2, "MicroMsg.LoadLibrary", "[+] [RE] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strJ), strJ);
                } catch (UnsatisfiedLinkError unused2) {
                    if (q.f222341a.c()) {
                        s(2, "MicroMsg.LoadLibrary", "[+] Try to load library with expansions", new Object[0]);
                        try {
                            if (q.f222341a.b(str)) {
                                return;
                            }
                        } catch (Throwable unused3) {
                            t("MicroMsg.LoadLibrary", e16, "[-] Fail to load library with expansions", new Object[0]);
                        }
                    }
                }
                b(str, strJ, classLoader);
                return;
            }
        }
        s(2, "MicroMsg.LoadLibrary", "[+] Try to load library [%s] with cl: %s", str, classLoader);
        String strI = i(str, classLoader);
        if (strI != null) {
            try {
                s(2, "MicroMsg.LoadLibrary", "[+] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strI), strI);
                b(str, strI, classLoader);
                return;
            } catch (UnsatisfiedLinkError unused4) {
                try {
                    Thread.sleep(5L);
                } catch (Throwable unused5) {
                }
                try {
                    s(2, "MicroMsg.LoadLibrary", "[+] [RE] Library [%s] was loaded, path: %s, origin: %s", str, b0Var.c(strI), strI);
                    b(str, strI, classLoader);
                    return;
                } catch (UnsatisfiedLinkError unused6) {
                }
            }
        } else {
            s(4, "MicroMsg.LoadLibrary", "[-] Fail to find library path", new Object[0]);
        }
        s(2, "MicroMsg.LoadLibrary", "[=] Try to load library with other ways", new Object[0]);
        s(2, "MicroMsg.LoadLibrary", "[+] Try to load with usual System API", new Object[0]);
        try {
            b0Var.b(str);
        } catch (Throwable th6) {
            t("MicroMsg.LoadLibrary", th6, "[-] Fail to load with usual System API", new Object[0]);
            if (q.f222341a.c()) {
                s(2, "MicroMsg.LoadLibrary", "[+] Try to load library with expansions", new Object[0]);
                try {
                    if (q.f222341a.b(str)) {
                        return;
                    }
                } catch (Throwable th7) {
                    t("MicroMsg.LoadLibrary", th7, "[-] Fail to load library with expansions", new Object[0]);
                }
            }
            p(str, classLoader, b0Var);
        }
    }

    public static void r(String str, b0 b0Var) {
        ClassLoader classLoader = d0.class.getClassLoader();
        Map map = f222279c;
        boolean[] zArr = (boolean[]) ((HashMap) map).get(str);
        if (zArr == null) {
            synchronized (map) {
                zArr = (boolean[]) ((HashMap) map).get(str);
                if (zArr == null) {
                    zArr = new boolean[]{false};
                    ((HashMap) map).put(str, zArr);
                }
            }
        }
        synchronized (zArr) {
            if (!zArr[0]) {
                q(str, classLoader, b0Var);
                zArr[0] = true;
            }
        }
    }

    public static void s(int i16, String str, String str2, Object... objArr) {
        ThreadLocal threadLocal = f222285i;
        Boolean bool = (Boolean) threadLocal.get();
        if (bool != null && bool.booleanValue()) {
            if (objArr == null || objArr.length == 0) {
                Log.println(i16, str, str2);
                return;
            } else {
                Log.println(i16, str, String.format(str2, objArr));
                return;
            }
        }
        threadLocal.set(Boolean.TRUE);
        if (i16 == 2) {
            m2.j(str, str2, objArr);
        } else if (i16 == 3) {
            m2.s(str, str2, objArr);
        } else if (i16 == 4) {
            m2.e(str, str2, objArr);
        }
        threadLocal.set(Boolean.FALSE);
    }

    public static void t(String str, Throwable th6, String str2, Object... objArr) {
        ThreadLocal threadLocal = f222286j;
        Boolean bool = (Boolean) threadLocal.get();
        if (bool == null || !bool.booleanValue()) {
            threadLocal.set(Boolean.TRUE);
            m2.n(str, th6, str2, objArr);
            threadLocal.set(Boolean.FALSE);
        } else {
            if (objArr == null || objArr.length == 0) {
                return;
            }
            String.format(str2, objArr);
        }
    }
}
