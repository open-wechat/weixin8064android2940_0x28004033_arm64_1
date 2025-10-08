package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.xwebsdk.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class d1 {

    /* renamed from: a */
    public static volatile boolean f246905a;

    public static void a(boolean z16) {
        boolean zB;
        boolean z17;
        int iD = XWalkEnvironment.d();
        if (iD > 0) {
            boolean zA = false;
            if (!(iD >= 100000000)) {
                boolean zR = t3.r(iD);
                boolean zQ = t3.q(iD);
                if (!zR && !zQ) {
                    w3.f("XWebCleaner", "checkFiles, skip for no version data dir, version:" + iD);
                    return;
                }
                if (!z16 && !w.a("CHECK_FILES_MD5_TIME_KEY", 7200000L)) {
                    w3.f("XWebCleaner", "checkFiles, skip check");
                    return;
                }
                SharedPreferences sharedPreferencesH = x3.h("UPDATEINFOTAG");
                if (sharedPreferencesH == null) {
                    w3.f("XWebCleaner", "checkFiles, invalid shared preferences");
                    return;
                }
                dg5.a.f211218a = null;
                dg5.a.f211219b = null;
                w3.f("XWebCleaner", "checkFiles, start check res files, version:" + iD);
                String strG = t3.g(iD, "reslist.config");
                File file = new File(strG);
                if (file.exists()) {
                    zB = u.b(iD, file);
                } else {
                    if ((iD >= 100000000) || iD < 362) {
                        w3.g("XWebCleaner", "doCheckResFiles, resConfigFile not exist, maybe test runtime or old runtime, path:" + strG);
                    } else {
                        t0.d(79L, 1);
                        w3.f("XWebCleaner", "doCheckResFiles, resConfigFile not exist, path:" + strG);
                        if ("true".equalsIgnoreCase(com.tencent.xweb.b.m().g("dis_res_config_file_check", "tools"))) {
                            w3.g("XWebCleaner", "doCheckResFiles, resConfigFile not exist and dis_res_config_file_check");
                        } else {
                            zB = false;
                        }
                    }
                    zB = true;
                }
                if (!zB) {
                    int i16 = sharedPreferencesH.getInt("lastCheckResVersion", -1);
                    sharedPreferencesH.edit().putInt("lastCheckResVersion", -1).commit();
                    if (i16 != iD) {
                        t0.d(77L, 1);
                        w3.f("XWebCleaner", "checkFiles, some res files corrupted at first time");
                    } else {
                        w3.f("XWebCleaner", "checkFiles, some res files corrupted");
                    }
                    t0.d(76L, 1);
                }
                w3.f("XWebCleaner", "checkFiles, start check installed files, version:" + iD);
                File fileF = f(iD);
                if (fileF == null) {
                    if (iD >= 100000000) {
                        w3.g("XWebCleaner", "doCheckFiles, configFile not exist, maybe test runtime or old runtime");
                    } else {
                        w3.g("XWebCleaner", "doCheckFiles, no config file");
                        t0.d(78L, 1);
                        if ("true".equalsIgnoreCase(com.tencent.xweb.b.m().g("dis_config_file_check", "tools"))) {
                            w3.f("XWebCleaner", "doCheckFiles, dis_config_file_check is true");
                        }
                    }
                    zA = true;
                } else {
                    zA = u.a(iD, fileF);
                }
                if (!zA) {
                    int i17 = sharedPreferencesH.getInt("lastCheckVersion", -1);
                    sharedPreferencesH.edit().putInt("lastCheckVersion", -1).commit();
                    if (i17 != iD) {
                        t0.d(64L, 1);
                        w3.f("XWebCleaner", "checkFiles, some installed files corrupted at first time");
                    } else {
                        w3.f("XWebCleaner", "checkFiles, some installed files corrupted");
                    }
                    t0.d(63L, 1);
                }
                if ("true".equalsIgnoreCase(com.tencent.xweb.b.m().g("disable_res_check", "tools"))) {
                    w3.f("XWebCleaner", "checkFiles, ignore res files check");
                    z17 = zA;
                } else {
                    z17 = zA & zB;
                }
                if (z17) {
                    sharedPreferencesH.edit().putInt("lastCheckVersion", iD).commit();
                    w3.f("XWebCleaner", "checkFiles success");
                    return;
                }
                StringBuilder sb6 = new StringBuilder("20250904,");
                sb6.append(XWalkEnvironment.d());
                sb6.append(",");
                sb6.append(zB ? 1 : 2);
                sb6.append(",");
                sb6.append(zA ? 1 : 2);
                sb6.append(",2,");
                String str = dg5.a.f211218a;
                if (str == null) {
                    str = "";
                }
                sb6.append(str);
                sb6.append(",");
                String str2 = dg5.a.f211219b;
                sb6.append(str2 != null ? str2 : "");
                String string = sb6.toString();
                w3.f("KVReportForCheckFiles", "report:" + string);
                t0.t(24525, string);
                w3.c("XWebCleaner", "checkFiles, check failed");
                o3.e(-1, null, a.b());
                return;
            }
        }
        w3.f("XWebCleaner", "checkFiles, invalid available version, version:" + iD);
    }

    public static void b(Context context) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        String str;
        long j16;
        long j17;
        int i16;
        String str2;
        String str3;
        String str4;
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        if (!x3.f().getBoolean("bEnableCheckStorage", false) && !com.tencent.xweb.b.m().h("enable_check_storage", "tools", false)) {
            w3.f("XWebCleaner", "checkStorage, disabled by command");
            return;
        }
        File[] fileArrListFiles = new File(context.getApplicationInfo().dataDir).listFiles();
        if (fileArrListFiles == null) {
            w3.c("XWebCleaner", "checkStorage failed, files is null");
            return;
        }
        dg5.d dVar = new dg5.d();
        int length = fileArrListFiles.length;
        int i17 = 0;
        long jG = 0;
        while (true) {
            list = dVar.f211230i;
            list2 = dVar.f211229h;
            list3 = dVar.f211228g;
            list4 = dVar.f211227f;
            list5 = dVar.f211226e;
            list6 = dVar.f211232k;
            str = BuildConfig.PLUGIN_NAME_OFFICE;
            if (i17 >= length) {
                break;
            }
            int i18 = length;
            File file = fileArrListFiles[i17];
            File[] fileArr = fileArrListFiles;
            String name = file.getName();
            int i19 = i17;
            if (name.startsWith("app_xwalk_") && file.isDirectory()) {
                jG += g(dVar, file, name);
            } else {
                if (name.equals("app_xweb_data") && file.isDirectory()) {
                    File[] fileArrListFiles2 = file.listFiles();
                    if (fileArrListFiles2 != null) {
                        for (File file2 : fileArrListFiles2) {
                            if (file2.getName().startsWith("xweb_") && file2.isDirectory()) {
                                jG += g(dVar, file2, file2.getName());
                            }
                        }
                    }
                    j16 = jG;
                } else {
                    boolean zStartsWith = name.startsWith("app_xwalkconfig");
                    String str5 = BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO;
                    String str6 = ", size:";
                    if (zStartsWith && file.isDirectory()) {
                        long j18 = v.j(file, true);
                        jG += j18;
                        w3.f("XWebCleaner", "checkStorage, config dir:" + name + ", size:" + v.k(j18));
                        dVar.f211222a = j18;
                    } else if (name.startsWith("app_xwalkplugin") && file.isDirectory()) {
                        File[] fileArrListFiles3 = file.listFiles();
                        if (fileArrListFiles3 != null) {
                            int length2 = fileArrListFiles3.length;
                            int i26 = 0;
                            long j19 = 0;
                            while (i26 < length2) {
                                int i27 = length2;
                                File file3 = fileArrListFiles3[i26];
                                File[] fileArr2 = fileArrListFiles3;
                                long j26 = jG;
                                long j27 = v.j(file3, !"cache".equalsIgnoreCase(file3.getName()));
                                if (j27 > 0) {
                                    j19 += j27;
                                    i16 = i26;
                                    w3.f("XWebCleaner", ">>>> getTotalPluginSize, plugin dir:" + file3.getName() + str6 + v.k(j27));
                                    hg5.l lVarE = hg5.m.e(file3);
                                    if (lVarE != null) {
                                        String str7 = lVarE.f261526a;
                                        if (!TextUtils.isEmpty(str7)) {
                                            boolean zStartsWith2 = str7.startsWith(BuildConfig.PLUGIN_NAME_PDF);
                                            int i28 = lVarE.f261527b;
                                            if (zStartsWith2) {
                                                ((ArrayList) list5).add(new dg5.c(dVar, i28, j27));
                                            } else if (str7.startsWith(BuildConfig.PLUGIN_NAME_WORD)) {
                                                ((ArrayList) list4).add(new dg5.c(dVar, i28, j27));
                                            } else if (str7.startsWith(BuildConfig.PLUGIN_NAME_EXCEL)) {
                                                ((ArrayList) list3).add(new dg5.c(dVar, i28, j27));
                                            } else if (str7.startsWith(BuildConfig.PLUGIN_NAME_PPT)) {
                                                ((ArrayList) list2).add(new dg5.c(dVar, i28, j27));
                                            } else {
                                                str2 = str;
                                                if (str7.startsWith(str2)) {
                                                    ((ArrayList) list).add(new dg5.c(dVar, i28, j27));
                                                    str3 = str6;
                                                    str4 = str5;
                                                } else {
                                                    str3 = str6;
                                                    if (str7.startsWith(BuildConfig.PLUGIN_NAME_TXT)) {
                                                        ((ArrayList) dVar.f211231j).add(new dg5.c(dVar, i28, j27));
                                                        str4 = str5;
                                                    } else {
                                                        str4 = str5;
                                                        if (str7.startsWith(str4)) {
                                                            ((ArrayList) list6).add(new dg5.c(dVar, i28, j27));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str5 = str4;
                                    str6 = str3;
                                    length2 = i27;
                                    jG = j26;
                                    str = str2;
                                    i26 = i16 + 1;
                                    fileArrListFiles3 = fileArr2;
                                } else {
                                    i16 = i26;
                                }
                                str2 = str;
                                str3 = str6;
                                str4 = str5;
                                str5 = str4;
                                str6 = str3;
                                length2 = i27;
                                jG = j26;
                                str = str2;
                                i26 = i16 + 1;
                                fileArrListFiles3 = fileArr2;
                            }
                            j16 = jG;
                            j17 = j19;
                        } else {
                            j16 = jG;
                            j17 = 0;
                        }
                        if (j17 > 0) {
                            w3.f("XWebCleaner", ">> getTotalPluginSize, plugin total size:" + v.k(j17));
                            dVar.f211223b = j17;
                        }
                    } else {
                        j16 = jG;
                    }
                }
                jG = j16;
            }
            i17 = i19 + 1;
            length = i18;
            fileArrListFiles = fileArr;
        }
        long j28 = jG;
        if (j28 > 0) {
            w3.f("XWebCleaner", "checkStorage, xweb total size:" + v.k(j28));
            dVar.f211224c = j28;
            StringBuilder sb6 = new StringBuilder("20250904,");
            sb6.append(XWalkEnvironment.d());
            sb6.append(",");
            sb6.append(XWalkEnvironment.j(XWalkEnvironment.f321769c, BuildConfig.PLUGIN_NAME_FULL_SCREEN_VIDEO));
            sb6.append(",");
            sb6.append(XWalkEnvironment.j(XWalkEnvironment.f321769c, BuildConfig.PLUGIN_NAME_PDF));
            sb6.append(",");
            sb6.append(XWalkEnvironment.j(XWalkEnvironment.f321769c, BuildConfig.PLUGIN_NAME_WORD));
            sb6.append(",");
            sb6.append(XWalkEnvironment.j(XWalkEnvironment.f321769c, BuildConfig.PLUGIN_NAME_EXCEL));
            sb6.append(",");
            sb6.append(XWalkEnvironment.j(XWalkEnvironment.f321769c, BuildConfig.PLUGIN_NAME_PPT));
            sb6.append(",");
            sb6.append(XWalkEnvironment.j(XWalkEnvironment.f321769c, str));
            sb6.append(",");
            List list7 = dVar.f211225d;
            sb6.append(dVar.a(list7));
            sb6.append(",");
            sb6.append(dVar.a(list6));
            sb6.append(",");
            sb6.append(dVar.a(list5));
            sb6.append(",");
            sb6.append(dVar.a(list4));
            sb6.append(",");
            sb6.append(dVar.a(list3));
            sb6.append(",");
            sb6.append(dVar.a(list2));
            sb6.append(",");
            sb6.append(dVar.a(list));
            sb6.append(",");
            sb6.append(dVar.f211222a);
            sb6.append(",");
            sb6.append(dVar.f211223b);
            sb6.append(",");
            sb6.append(dVar.f211224c);
            sb6.append(",");
            sb6.append(((ArrayList) list7).size());
            sb6.append(",");
            sb6.append(((ArrayList) list6).size());
            sb6.append(",");
            sb6.append(((ArrayList) list5).size());
            sb6.append(",");
            sb6.append(((ArrayList) list4).size());
            sb6.append(",");
            sb6.append(((ArrayList) list3).size());
            sb6.append(",");
            sb6.append(((ArrayList) list2).size());
            sb6.append(",");
            sb6.append(((ArrayList) list).size());
            String string = sb6.toString();
            w3.f("KVReportForCheckStorage", "report:" + string);
            t0.t(24156, string);
        }
    }

    public static void c(File[] fileArr, HashSet hashSet, int i16, int i17, int i18) {
        for (File file : fileArr) {
            int iE = e(file);
            if (iE < 0) {
                w3.f("XWebCleaner", "clearOldVersion, ignore file:" + file.getName());
            } else {
                if (hashSet.contains("" + iE)) {
                    w3.f("XWebCleaner", "clearOldVersion, version in keep list:" + iE);
                } else {
                    boolean zH = com.tencent.xweb.b.m().h("keep_nearest_version", "tools", false);
                    eg5.k kVar = XWalkEnvironment.f321767a;
                    boolean z16 = true;
                    if (zH ? iE <= 0 || iE >= i16 || iE == XWalkEnvironment.d() || iE == i17 || iE == i18 : iE <= 0 || iE > i16 || iE == XWalkEnvironment.d() || iE == i17 || iE == i18) {
                        z16 = false;
                    }
                    if (z16) {
                        try {
                            if (o3.d(iE)) {
                                w3.f("XWebCleaner", "clearOldVersion, keep version:" + iE + ", core using, shouldKeepNearestVersion:" + zH);
                            } else {
                                h(iE);
                                v.h(file.getAbsolutePath());
                                w3.f("XWebCleaner", "clearOldVersion, clear version:" + iE + ", core not using, shouldKeepNearestVersion:" + zH);
                                t0.e(577L, 65L, 1L);
                            }
                        } catch (Throwable th6) {
                            w3.f("XWebCleaner", "clearOldVersion failed, error:" + th6);
                            t0.e(577L, 66L, 1L);
                        }
                    } else {
                        w3.f("XWebCleaner", "clearOldVersion, keep version:" + iE + ", shouldKeepNearestVersion:" + zH);
                        StringBuilder sb6 = new StringBuilder("tryCleanUselessFiles, version:");
                        sb6.append(iE);
                        w3.f("XWebCleaner", sb6.toString());
                        File file2 = new File(t3.n(iE));
                        if (file2.exists() && file2.isDirectory()) {
                            File file3 = new File(file2, "BrowserMetrics");
                            if (file3.exists() && file3.isDirectory()) {
                                w3.f("XWebCleaner", "tryCleanUselessFiles, delete BrowserMetrics");
                                v.h(file3.getAbsolutePath());
                            }
                            if (!new File(t3.b(iE)).exists()) {
                                w3.g("XWebCleaner", "tryCleanDownloadedZip, base.apk file not exist");
                            } else if (new File(t3.f(iE)).exists()) {
                                String strE = t3.e(iE);
                                w3.f("XWebCleaner", "tryCleanDownloadedZip, delete downloaded zip result:" + v.i(strE) + ", path:" + strE);
                                String strC = t3.c(iE);
                                w3.f("XWebCleaner", "tryCleanDownloadedZip, delete downloaded 7zip result:" + v.i(strC) + ", path:" + strC);
                            } else {
                                w3.g("XWebCleaner", "tryCleanDownloadedZip, extracted_core directory not exist");
                            }
                        } else {
                            w3.g("XWebCleaner", "tryCleanUselessFiles, version dir not exist");
                        }
                    }
                }
            }
        }
    }

    public static boolean d(int i16) {
        w3.f("XWebCleaner", "clearVersion start, version:" + i16);
        if (i16 <= 0) {
            w3.g("XWebCleaner", "clearVersion failed, version is not valid");
            return false;
        }
        Context context = XWalkEnvironment.f321769c;
        if (context == null || context.getApplicationInfo() == null || context.getApplicationInfo().dataDir == null) {
            w3.g("XWebCleaner", "clearVersion failed, context is null");
            return false;
        }
        File file = new File(context.getApplicationInfo().dataDir);
        if (!file.exists()) {
            w3.g("XWebCleaner", "clearVersion failed, dataDir not exist");
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            w3.g("XWebCleaner", "clearVersion failed, files is null");
            return false;
        }
        for (File file2 : fileArrListFiles) {
            int iE = e(file2);
            if (iE > 0 && iE == i16 && v.h(file2.getAbsolutePath())) {
                w3.f("XWebCleaner", "clearVersion, version:" + iE);
                h(i16);
                return true;
            }
            if (file2.getName().equals("app_xweb_data") && file2.isDirectory()) {
                File[] fileArrListFiles2 = file2.listFiles();
                if (fileArrListFiles2 == null) {
                    w3.c("XWebCleaner", "clearVersion, subFiles is null");
                } else {
                    for (File file3 : fileArrListFiles2) {
                        int iE2 = e(file3);
                        if (iE2 > 0 && iE2 == i16 && v.h(file2.getAbsolutePath())) {
                            w3.f("XWebCleaner", "clearVersion, version:" + iE2);
                            h(iE2);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static int e(File file) {
        if (file == null) {
            return -1;
        }
        String name = file.getName();
        if (name.startsWith("app_xwalk_") && file.isDirectory()) {
            try {
                return Integer.parseInt(name.substring(10));
            } catch (Throwable th6) {
                w3.d("XWebCleaner", "getApkVersion error, strFileName:" + name + ", error", th6);
            }
        } else if (name.startsWith("xweb_") && file.isDirectory()) {
            try {
                return Integer.parseInt(name.substring(5));
            } catch (Throwable th7) {
                w3.d("XWebCleaner", "getApkVersion error, strFileName:" + name + ", error", th7);
            }
        }
        return -1;
    }

    public static File f(int i16) {
        try {
            String strK = t3.k(i16, "filelist.config");
            File file = new File(strK);
            if (file.exists()) {
                w3.f("XWebCleaner", "getFileListConfigFile, path:" + strK);
                return file;
            }
            String strG = t3.g(i16, "filelist.config");
            File file2 = new File(strG);
            if (!file2.exists()) {
                return null;
            }
            w3.f("XWebCleaner", "getFileListConfigFile, path:" + strG);
            return file2;
        } catch (Throwable th6) {
            w3.d("XWebCleaner", "getFileListConfigFile error", th6);
            return null;
        }
    }

    public static long g(dg5.d dVar, File file, String str) {
        long j16 = v.j(file, false);
        long j17 = 0;
        if (j16 > 0) {
            j17 = 0 + j16;
            w3.f("XWebCleaner", ">>>> getTotalCoreSize, xweb dir:" + str + ", size:" + v.k(j16));
            int iE = e(file);
            if (iE > 0) {
                ((ArrayList) dVar.f211225d).add(new dg5.c(dVar, iE, j16));
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    w3.f("XWebCleaner", ">>>> getTotalCoreSize, xweb sub dir:" + file2.getName() + ", size:" + v.k(v.j(file2, true)));
                }
            }
        }
        return j17;
    }

    public static void h(int i16) {
        String str;
        w3.f("XWebCleaner", "tryCleanVersionCache, version:" + i16);
        Context context = XWalkEnvironment.f321769c;
        String str2 = null;
        if (context == null || context.getCacheDir() == null) {
            str = null;
        } else {
            str = XWalkEnvironment.f321769c.getCacheDir() + File.separator + "xweb_cache";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        if (str != null) {
            str2 = str + File.separator + "xweb_" + i16;
            File file2 = new File(str2);
            if (!file2.exists()) {
                file2.mkdirs();
            }
        }
        if (str2 == null) {
            w3.g("XWebCleaner", "tryCleanVersionCache, cacheDir is null");
            return;
        }
        File file3 = new File(str2);
        if (file3.exists() && file3.isDirectory()) {
            w3.f("XWebCleaner", "tryCleanVersionCache, delete cacheDir:" + file3.getAbsolutePath());
            v.h(file3.getAbsolutePath());
        }
    }

    public static void i(Context context, boolean z16) {
        if (!z16 && !w.a("CLEAR_OLD_APK", 86400000L)) {
            w3.f("XWebCleaner", "tryClearOldVersion, time not up");
            return;
        }
        if (context == null) {
            w3.c("XWebCleaner", "clearOldVersion failed, invalid context");
            return;
        }
        File file = new File(context.getApplicationInfo().dataDir);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            w3.c("XWebCleaner", "clearOldVersion failed, files is null");
            return;
        }
        int iD = XWalkEnvironment.d();
        int iMax = 0;
        for (File file2 : fileArrListFiles) {
            int iE = e(file2);
            if (iE >= 0 && iE != iD && iE >= iMax) {
                iMax = iE;
            }
        }
        File[] fileArrListFiles2 = new File(file, "app_xweb_data").listFiles();
        if (fileArrListFiles2 == null) {
            w3.g("XWebCleaner", "clearOldVersion, filesNew is null");
        } else {
            int i16 = 0;
            for (File file3 : fileArrListFiles2) {
                int iE2 = e(file3);
                if (iE2 >= 0 && iE2 != iD && iE2 >= i16) {
                    i16 = iE2;
                }
            }
            iMax = Math.max(i16, iMax);
        }
        int iG = XWalkEnvironment.g("armeabi-v7a");
        int iG2 = XWalkEnvironment.g("arm64-v8a");
        w3.f("XWebCleaner", "clearOldVersion, availableVersion:" + iD + ", newstVersion:" + iMax + ", newstVerForArm32:" + iG + ", newstVerForArm64:" + iG2);
        String strG = com.tencent.xweb.b.m().g("KEEP_XWEB_CORE_LIST", "tools");
        StringBuilder sb6 = new StringBuilder("getKeepVersionSet, KEEP_XWEB_CORE_LIST:");
        sb6.append(strG);
        w3.f("XWebCleaner", sb6.toString());
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(strG)) {
            String[] strArrSplit = strG.split(";");
            if (strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str.trim())) {
                        hashSet.add(str.trim());
                    }
                }
            }
        }
        c(fileArrListFiles, hashSet, iMax, iG, iG2);
        if (fileArrListFiles2 != null) {
            c(fileArrListFiles2, hashSet, iMax, iG, iG2);
        }
    }

    public static void j(Context context, boolean z16) {
        if (z16 || w.a("clear_test_settings", 2592000000L)) {
            w3.f("XWebCleaner", "tryClearTestSetting");
            try {
                com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
                SharedPreferences sharedPreferencesF = x3.f();
                if (sharedPreferencesF != null) {
                    sharedPreferencesF.edit().clear().commit();
                }
            } catch (Throwable th6) {
                w3.d("XWebCleaner", "tryClearTestSetting error", th6);
            }
        }
    }
}
