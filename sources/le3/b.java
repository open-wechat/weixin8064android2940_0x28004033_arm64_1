package le3;

import android.app.ActivityManager;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z6;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes6.dex */
public abstract class b {
    public static String a(String str) {
        if (TextUtils.equals(str, "armeabi") || TextUtils.equals(str, "armeabi-v7a")) {
            return "arm";
        }
        if (TextUtils.equals(str, "arm64-v8a")) {
            return "arm64";
        }
        if (TextUtils.equals(str, "mips")) {
            return "mips";
        }
        if (TextUtils.equals(str, "mips64")) {
            return "mips64";
        }
        if (TextUtils.equals(str, "x86")) {
            return "x86";
        }
        if (TextUtils.equals(str, "x86_64")) {
            return "x86_64";
        }
        throw new IllegalArgumentException("unknown abi: " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.BufferedInputStream, java.io.Closeable, java.io.InputStream] */
    public static void b(r6 r6Var, r6 r6Var2, t6 t6Var, String str) throws Throwable {
        ZipOutputStream zipOutputStream;
        ZipOutputStream zipOutputStream2 = null;
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(w6.I(r6Var2)));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (r6Var.w()) {
                r6[] r6VarArrF = t6Var != null ? r6Var.F(t6Var) : r6Var.E();
                if (r6VarArrF != null) {
                    arrayList.addAll(Arrays.asList(r6VarArrF));
                }
            } else {
                arrayList.add(r6Var);
            }
            while (!arrayList.isEmpty()) {
                r6 r6Var3 = (r6) arrayList.remove(0);
                String strSubstring = r6Var3.o().substring(r6Var.o().length());
                if (strSubstring.startsWith("/")) {
                    strSubstring = strSubstring.substring(1);
                }
                if (strSubstring.isEmpty()) {
                    strSubstring = r6Var3.getName();
                }
                if (r6Var3.w() && !strSubstring.endsWith("/")) {
                    strSubstring = strSubstring + "/";
                }
                ZipEntry zipEntry = new ZipEntry(strSubstring);
                zipEntry.setMethod(8);
                try {
                    zipOutputStream.putNextEntry(zipEntry);
                    if (r6Var3.w()) {
                        r6[] r6VarArrF2 = t6Var != null ? r6Var3.F(t6Var) : r6Var3.E();
                        if (r6VarArrF2 != null) {
                            arrayList.addAll(Arrays.asList(r6VarArrF2));
                        }
                    } else {
                        byte[] bArr = new byte[4096];
                        try {
                            ?? bufferedInputStream = new BufferedInputStream(w6.D(r6Var3));
                            while (true) {
                                try {
                                    int i16 = bufferedInputStream.read(bArr);
                                    if (i16 <= 0) {
                                        break;
                                    } else {
                                        zipOutputStream.write(bArr, 0, i16);
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    zipOutputStream2 = bufferedInputStream;
                                    zipOutputStream.flush();
                                    wm5.d.a(zipOutputStream2);
                                    throw th;
                                }
                            }
                            zipOutputStream.flush();
                            wm5.d.a(bufferedInputStream);
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                } finally {
                    zipOutputStream.closeEntry();
                }
            }
            if (!TextUtils.isEmpty(str)) {
                zipOutputStream.setComment(str);
            }
            wm5.d.a(zipOutputStream);
        } catch (Throwable th9) {
            th = th9;
            zipOutputStream2 = zipOutputStream;
            wm5.d.a(zipOutputStream2);
            throw th;
        }
    }

    public static r6 c(String str, String str2) throws IOException {
        r6 r6Var = new r6(new r6(a3.f181960a.getExternalCacheDir(), ke3.b.a("\u00a2\u00b4\u00bd\u00be\u0098\u00a4\u00a8\u00a3\u00a4")), str + str2);
        r6Var.r().H();
        if (r6Var.k()) {
            return r6Var;
        }
        throw new IOException("cannot createNewFile:" + r6Var.o());
    }

    public static int d(String str) {
        BufferedReader bufferedReader;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (TextUtils.equals(runningAppProcessInfo.processName, str)) {
                    return runningAppProcessInfo.pid;
                }
            }
        }
        for (r6 r6Var : new r6(z7.a("/proc")).E()) {
            if (TextUtils.isDigitsOnly(r6Var.getName()) && r6Var.h()) {
                r6 r6Var2 = new r6(r6Var, "cmdline");
                if (r6Var2.h()) {
                    BufferedReader bufferedReader2 = null;
                    try {
                        bufferedReader = new BufferedReader(new z6(r6Var2));
                    } catch (Throwable unused) {
                    }
                    try {
                        if (str.equals(bufferedReader.readLine().trim())) {
                            try {
                                int i16 = Integer.parseInt(r6Var.getName().trim(), 10);
                                wm5.d.a(bufferedReader);
                                return i16;
                            } catch (Throwable unused2) {
                                wm5.d.a(bufferedReader);
                                return 0;
                            }
                        }
                        wm5.d.a(bufferedReader);
                    } catch (Throwable unused3) {
                        bufferedReader2 = bufferedReader;
                        wm5.d.a(bufferedReader2);
                    }
                } else {
                    continue;
                }
            }
        }
        return 0;
    }

    public static r6 e() throws IOException {
        r6 r6Var = new r6(a3.f181960a.getApplicationInfo().sourceDir);
        k(r6Var);
        return r6Var;
    }

    public static r6 f() throws IOException {
        r6 r6Var = new r6(a3.f181960a.getApplicationInfo().sourceDir);
        for (String str : Build.SUPPORTED_ABIS) {
            r6 r6Var2 = new r6(r6Var.r(), "lib/".concat(a(str)));
            if (r6Var2.h()) {
                return r6Var2;
            }
        }
        throw new IOException("cannot find readable lib dir.");
    }

    public static r6 g() throws IOException {
        r6 r6Var = new r6(a3.f181960a.getApplicationInfo().sourceDir);
        for (String str : Build.SUPPORTED_ABIS) {
            r6 r6Var2 = new r6(r6Var.r(), "oat/" + a(str) + "/base.odex");
            if (r6Var2.h()) {
                return r6Var2;
            }
        }
        throw new IOException("cannot find readable base odex path.");
    }

    public static r6 h() throws IOException {
        r6 r6Var = new r6(a3.f181960a.getApplicationInfo().sourceDir);
        for (String str : Build.SUPPORTED_ABIS) {
            r6 r6Var2 = new r6(r6Var.r(), "oat/" + a(str) + "/base.vdex");
            if (r6Var2.h()) {
                return r6Var2;
            }
        }
        throw new IOException("cannot find readable base vdex path.");
    }

    public static r6 i(String str) throws IOException {
        int iD = d(str);
        if (iD == 0) {
            throw new IOException("cannot find process: " + str);
        }
        r6 r6Var = new r6("/proc/" + iD + "/maps");
        k(r6Var);
        return r6Var;
    }

    public static r6 j(String str) throws IOException {
        int iD = d(str);
        if (iD == 0) {
            throw new IOException("cannot find process: " + str);
        }
        r6 r6Var = new r6("/proc/" + iD + "/smaps");
        k(r6Var);
        return r6Var;
    }

    public static r6 k(r6 r6Var) throws IOException {
        if (r6Var.h()) {
            return r6Var;
        }
        throw new IOException("cannot read file: " + r6Var.o());
    }
}
