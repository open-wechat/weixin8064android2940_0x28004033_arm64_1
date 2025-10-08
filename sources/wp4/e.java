package wp4;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.system.Os;
import android.webkit.MimeTypeMap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import qd3.p;

/* loaded from: classes9.dex */
public abstract class e {

    /* renamed from: a */
    public static final String f394261a = "/storage/emulated/" + (Process.myUid() / 100000) + "/";

    /* renamed from: b */
    public static Boolean f394262b = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00a0 A[PHI: r0 r3
  0x00a0: PHI (r0v13 java.lang.String) = (r0v8 java.lang.String), (r0v37 java.lang.String) binds: [B:133:0x009e, B:121:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r3v4 android.database.Cursor) = (r3v3 android.database.Cursor), (r3v16 android.database.Cursor) binds: [B:133:0x009e, B:121:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00f0 A[Catch: Exception -> 0x011a, all -> 0x013a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x011a, blocks: (B:145:0x00f0, B:149:0x00fe, B:150:0x0100, B:152:0x0106, B:153:0x010a), top: B:178:0x00ee }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0145  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair b(android.content.ContentResolver r19, android.net.Uri r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wp4.e.b(android.content.ContentResolver, android.net.Uri):android.util.Pair");
    }

    public static final String c(ContentResolver contentResolver, Uri uri, int i16) throws Throwable {
        OutputStream outputStreamI;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (uri == null) {
            return null;
        }
        String type = contentResolver.getType(uri);
        File cacheDir = a3.f181960a.getCacheDir();
        StringBuilder sb6 = new StringBuilder("share_img_tmp_");
        sb6.append(z2.a(System.currentTimeMillis() + "_" + uri));
        sb6.append(i16);
        sb6.append(d(type));
        r6 r6Var = new r6(cacheDir, sb6.toString());
        r6Var.l();
        try {
            outputStreamI = w6.I(r6Var);
            try {
                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i17 = inputStreamOpenInputStream.read(bArr);
                                if (i17 <= 0) {
                                    String strO = r6Var.o();
                                    x8.v1(inputStreamOpenInputStream);
                                    x8.v1(outputStreamI);
                                    return strO;
                                }
                                outputStreamI.write(bArr, 0, i17);
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            inputStream = inputStreamOpenInputStream;
                            x8.v1(inputStream);
                            x8.v1(outputStreamI);
                            throw th;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        m2.n("MicroMsg.ShareUtil", e, "copy google photo img fail", new Object[0]);
                        x8.v1(inputStreamOpenInputStream);
                        x8.v1(outputStreamI);
                        return null;
                    }
                }
            } catch (Exception e17) {
                e = e17;
                inputStreamOpenInputStream = null;
            } catch (Throwable th7) {
                th = th7;
                x8.v1(inputStream);
                x8.v1(outputStreamI);
                throw th;
            }
        } catch (Exception e18) {
            e = e18;
            inputStreamOpenInputStream = null;
            outputStreamI = null;
        } catch (Throwable th8) {
            th = th8;
            outputStreamI = null;
        }
        x8.v1(inputStreamOpenInputStream);
        x8.v1(outputStreamI);
        return null;
    }

    public static String d(String str) {
        String[] strArrSplit;
        if (x8.K0(str)) {
            return "";
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if ((extensionFromMimeType == null || extensionFromMimeType.length() == 0) && (strArrSplit = str.split("/")) != null && strArrSplit.length > 1) {
            extensionFromMimeType = strArrSplit[1];
        }
        return "." + extensionFromMimeType;
    }

    public static String f(String str) {
        OutputStream outputStream;
        FileInputStream fileInputStream;
        String canonicalPath;
        if (x8.K0(str)) {
            m2.e("MicroMsg.ShareUtil", "[-] path is null.", null);
            return null;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m2.s("MicroMsg.ShareUtil", "[!] only do copy on system below api 29.", null);
            return str;
        }
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                FileDescriptor fd6 = fileInputStream2.getFD();
                Method declaredMethod = FileDescriptor.class.getDeclaredMethod("getInt$", new Class[0]);
                declaredMethod.setAccessible(true);
                try {
                    canonicalPath = Os.readlink("/proc/self/fd/" + ((Integer) declaredMethod.invoke(fd6, new Object[0])).intValue());
                } catch (Throwable th6) {
                    m2.n("MicroMsg.ShareUtil", th6, "[-] Fail to call readlink.", new Object[0]);
                    try {
                        canonicalPath = new File(str).getCanonicalPath();
                    } catch (Throwable unused) {
                        m2.n("MicroMsg.ShareUtil", th6, "[-] Fail to call getCanonicalPath.", new Object[0]);
                        canonicalPath = str;
                    }
                }
                m2.j("MicroMsg.ShareUtil", "[+] getPathToSafePlace, oldPath: %s, resolvedPath: %s", str, canonicalPath);
                if (!str.equalsIgnoreCase(canonicalPath) && !h(str).equalsIgnoreCase(h(canonicalPath))) {
                    m2.s("MicroMsg.ShareUtil", "[!] getPathToSafePlace, oldPath[%s] is not equal to resolvedPath[%s], return null.", str, canonicalPath);
                    x8.v1(fileInputStream2);
                    return null;
                }
                if (!x8.S0(canonicalPath)) {
                    m2.s("MicroMsg.ShareUtil", "[!] getPathToSafePlace, resolvedPath[%s](orig:%s) is not allowed to be a copy source, return null.", canonicalPath, str);
                    x8.v1(fileInputStream2);
                    return null;
                }
                r7 r7Var = q7.f199827a;
                r6 r6Var = new r6(vj0.b.i0("cpsafe"), new File(canonicalPath).getName());
                OutputStream outputStreamI = w6.I(r6Var);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i16 = fileInputStream2.read(bArr);
                        if (i16 == -1) {
                            String strI = w6.i(r6Var.o(), false);
                            m2.j("MicroMsg.ShareUtil", "[+] getPathToSafePlace, copy done, oldPath: %s, returnPath: %s", str, strI);
                            x8.v1(outputStreamI);
                            x8.v1(fileInputStream2);
                            return strI;
                        }
                        outputStreamI.write(bArr, 0, i16);
                    }
                } catch (Throwable th7) {
                    outputStream = outputStreamI;
                    th = th7;
                    fileInputStream = fileInputStream2;
                    try {
                        m2.n("MicroMsg.ShareUtil", th, "[-] Failure when check and copy path '%s' to safe place.", str);
                        return null;
                    } finally {
                        x8.v1(outputStream);
                        x8.v1(fileInputStream);
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                fileInputStream = fileInputStream2;
                outputStream = null;
            }
        } catch (Throwable th9) {
            th = th9;
            outputStream = null;
            fileInputStream = null;
        }
    }

    public static String g(String str) {
        if (x8.K0(str)) {
            return "";
        }
        return p.Ba() + z2.a(str + System.currentTimeMillis());
    }

    public static String h(String str) {
        if (x8.K0(str)) {
            return str;
        }
        if (str.startsWith("/sdcard/")) {
            return str.substring(8);
        }
        String str2 = f394261a;
        return str.startsWith(str2) ? str.substring(str2.length()) : str;
    }
}
