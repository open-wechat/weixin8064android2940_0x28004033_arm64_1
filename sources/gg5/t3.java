package gg5;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class t3 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(int r9) {
        /*
            com.tencent.xweb.b r0 = com.tencent.xweb.b.m()
            java.lang.String r1 = "min_apk_version_for_new_data_dir"
            java.lang.String r2 = "tools"
            r3 = -1
            int r0 = r0.i(r1, r2, r3)
            r1 = 0
            if (r0 != r3) goto L12
            return r1
        L12:
            com.tencent.xweb.b r3 = com.tencent.xweb.b.m()
            java.lang.String r4 = "min_apk_version_ignore_list"
            java.lang.String r2 = r3.g(r4, r2)
            r3 = 1
            if (r2 == 0) goto L45
            java.lang.String r4 = ""
            boolean r4 = r2.equalsIgnoreCase(r4)
            if (r4 != 0) goto L45
            java.lang.String r4 = ","
            java.lang.String[] r4 = r2.split(r4)
            int r5 = r4.length
            if (r5 <= 0) goto L45
            java.lang.String r5 = java.lang.String.valueOf(r9)
            int r6 = r4.length
            r7 = r1
        L36:
            if (r7 >= r6) goto L45
            r8 = r4[r7]
            boolean r8 = r5.equals(r8)
            if (r8 == 0) goto L42
            r4 = r3
            goto L46
        L42:
            int r7 = r7 + 1
            goto L36
        L45:
            r4 = r1
        L46:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "isVersionInMinApkVersionIgnoreList, result:"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = ", version:"
            r5.append(r6)
            r5.append(r9)
            java.lang.String r6 = ", data:"
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            java.lang.String r5 = "CommandCfg"
            gg5.w3.f(r5, r2)
            if (r9 < r0) goto L6e
            if (r4 != 0) goto L6e
            r1 = r3
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.t3.a(int):boolean");
    }

    public static String b(int i16) {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(n(i16));
        String str = File.separator;
        sb7.append(str);
        sb7.append("apk");
        String string = sb7.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        sb6.append(string);
        sb6.append(str);
        sb6.append("base.apk");
        return sb6.toString();
    }

    public static String c(int i16) {
        return d(i16) + File.separator + "base.7z";
    }

    public static String d(int i16) {
        String str;
        if (r(i16)) {
            str = n(i16) + File.separator + "zip";
        } else if (a(i16)) {
            w3.f("XWebFileUtil", "getDownloadZipPath, version:" + i16 + ", use new data dir");
            str = p(i16) + File.separator + "zip";
        } else {
            str = n(i16) + File.separator + "zip";
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String e(int i16) {
        return d(i16) + File.separator + "base.zip";
    }

    public static String f(int i16) {
        String str = n(i16) + File.separator + "extracted_xwalkcore";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String g(int i16, String str) {
        return f(i16) + File.separator + str;
    }

    public static String h(Context context, int i16, String str) {
        if (context == null) {
            w3.c("XWebFileUtil", "getExtractedCoreFile with context, context is null");
            return "";
        }
        String strO = o(context, i16);
        if (strO.isEmpty()) {
            w3.c("XWebFileUtil", "getExtractedCoreFile with context, versionDir is empty");
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strO);
        String str2 = File.separator;
        sb6.append(str2);
        sb6.append("extracted_xwalkcore");
        sb6.append(str2);
        sb6.append(str);
        return sb6.toString();
    }

    public static String i(int i16) {
        String str = n(i16) + File.separator + ShareConstants.DEX_PATH;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String j(int i16) {
        String str = n(i16) + File.separator + "patch_temp_decompress";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String k(int i16, String str) {
        return j(i16) + File.separator + str;
    }

    public static String l() {
        return XWalkEnvironment.f321769c.getDir("xwalkplugin", 0).getAbsolutePath();
    }

    public static String m() {
        String strL = l();
        if (strL.isEmpty()) {
            w3.c("XWebFileUtil", "getPluginTempDir error, baseDir is empty");
            return "";
        }
        String str = strL + File.separator + "plugintemp";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static String n(int i16) {
        if (i16 <= 0) {
            w3.g("XWebFileUtil", "getVersionDataDir, version <= 0, version:" + i16);
            return "";
        }
        if (q(i16)) {
            return p(i16);
        }
        String absolutePath = XWalkEnvironment.f321769c.getDir("xwalk_" + i16, 0).getAbsolutePath();
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return absolutePath;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String o(android.content.Context r5, int r6) {
        /*
            if (r5 != 0) goto Lc
            java.lang.String r5 = "XWebFileUtil"
            java.lang.String r6 = "getVersionDir with context, context is null"
            gg5.w3.c(r5, r6)
            java.lang.String r5 = ""
            return r5
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "xweb_data"
            r2 = 0
            java.io.File r1 = r5.getDir(r1, r2)
            java.lang.String r1 = r1.getAbsolutePath()
            r0.append(r1)
            java.lang.String r1 = java.io.File.separator
            r0.append(r1)
            java.lang.String r3 = "xweb_"
            r0.append(r3)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.io.File r3 = new java.io.File
            r3.<init>(r0)
            boolean r4 = r3.exists()
            if (r4 == 0) goto L69
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r3 = r3.getAbsolutePath()
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = "zip"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.io.File r3 = new java.io.File
            r3.<init>(r1)
            boolean r1 = r3.exists()
            if (r1 == 0) goto L69
            boolean r1 = r3.isDirectory()
            if (r1 == 0) goto L69
            r1 = 1
            goto L6a
        L69:
            r1 = r2
        L6a:
            if (r1 == 0) goto L6d
            return r0
        L6d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "xwalk_"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.io.File r5 = r5.getDir(r6, r2)
            java.lang.String r5 = r5.getAbsolutePath()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.t3.o(android.content.Context, int):java.lang.String");
    }

    public static String p(int i16) {
        String str = XWalkEnvironment.f321769c.getDir("xweb_data", 0).getAbsolutePath() + File.separator + "xweb_" + i16;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public static boolean q(int i16) {
        String str = XWalkEnvironment.f321769c.getApplicationInfo().dataDir;
        if (str == null) {
            return false;
        }
        File file = new File(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(file.getAbsolutePath());
        String str2 = File.separator;
        sb6.append(str2);
        sb6.append("app_xweb_data");
        sb6.append(str2);
        sb6.append("xweb_");
        sb6.append(i16);
        File file2 = new File(sb6.toString());
        if (!file2.exists()) {
            return false;
        }
        File file3 = new File(file2.getAbsolutePath() + str2 + "zip");
        return file3.exists() && file3.isDirectory();
    }

    public static boolean r(int i16) {
        String str = XWalkEnvironment.f321769c.getApplicationInfo().dataDir;
        if (str == null) {
            return false;
        }
        File file = new File(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(file.getAbsolutePath());
        String str2 = File.separator;
        sb6.append(str2);
        sb6.append("app_xwalk_");
        sb6.append(i16);
        File file2 = new File(sb6.toString());
        if (!file2.exists()) {
            return false;
        }
        File file3 = new File(file2.getAbsolutePath() + str2 + "apk" + str2 + "base.apk");
        return file3.exists() && file3.isFile();
    }

    public static boolean s(int i16, String str) {
        File file = new File(f(i16) + File.separator + str);
        return file.exists() && file.isFile();
    }
}
