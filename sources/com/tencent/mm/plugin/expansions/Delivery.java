package com.tencent.mm.plugin.expansions;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import rd5.t0;
import rg0.j1;

/* loaded from: classes11.dex */
final class Delivery {
    private static final int ERR_CODE_TIMEOUT = 10001;
    private static final int ERR_CODE_USER_CONFIRM = 10002;
    private static final String MODULE_NAME = "delivery";
    private static final int REQ_CODE_USER_CONFIRM = 10002;
    private static final String TAG = "MicroMsg.exp.Delivery";
    static boolean postDumping;
    static boolean preDumping;
    private static WeakReference<Context> sAttachedContext;
    private static sv4.c sBehavior;
    private static ga.b sDeliveryManager;
    private byte _hellAccFlag_;
    private static final List<File> sAllNativeLibDirs = new LinkedList();
    private static final List<String> sLoadedLibs = new LinkedList();
    private static final List<String> sLoadingLibs = new LinkedList();
    private static Map<String, List<String>> baseSoDepsMap = new HashMap();
    private static Map<String, List<String>> depsMap = new HashMap();
    private static boolean preloadSO = false;

    public static /* synthetic */ ga.b access$300() {
        return null;
    }

    private static void checkInit() {
        throw new IllegalStateException("#init is not yet done!");
    }

    private static void doRequest(e eVar) {
        checkInit();
        m2.j(TAG, "#doRequest, isInstalled = " + isInstalled(), null);
        if (isInstalled()) {
            if (eVar != null) {
                eVar.onSuccess(MODULE_NAME);
            }
        } else {
            preloadLibrary();
            new AtomicBoolean();
            new AtomicInteger(0);
            throw new RuntimeException("stub!");
        }
    }

    public static void dumpApkLibEntry(File file) {
        m2.j(TAG, " split-apk " + file.getAbsolutePath(), null);
        if (!file.isFile()) {
            m2.j(TAG, " not file, skip", null);
            return;
        }
        try {
            ZipFile zipFile = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    String name = enumerationEntries.nextElement().getName();
                    if (name.endsWith(".so")) {
                        m2.j(TAG, " > " + name, null);
                    }
                }
                zipFile.close();
            } finally {
            }
        } catch (Throwable th6) {
            m2.n(TAG, th6, "dumpApkLibEntry fail", new Object[0]);
        }
    }

    public static void dumpAppClassLoader() {
        m2.j(TAG, "dumping classloader", null);
        Iterator<File> it = getNativeLibraryDirectoriesCompat(Delivery.class.getClassLoader()).iterator();
        while (it.hasNext()) {
            dumpFiles(it.next());
        }
    }

    public static void dumpFiles(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    dumpFiles(file2);
                }
                return;
            }
            return;
        }
        if (!file.getAbsolutePath().contains(".apk!/lib")) {
            m2.j(TAG, " > " + file.getAbsolutePath(), null);
        } else {
            dumpApkLibEntry(new File(file.getAbsolutePath().substring(0, file.getAbsolutePath().indexOf(".apk!/lib")) + ".apk"));
        }
    }

    private static void dumping() {
        com.facebook.soloader.d0[] d0VarArr;
        m2.j(TAG, "dumping SoLoader", null);
        if (!v9.f182561c && !v9.f182560b) {
            m2.j(TAG, "skip, no debug env", null);
            return;
        }
        try {
            boolean z16 = com.facebook.soloader.c0.f25633a;
            synchronized (com.facebook.soloader.c0.class) {
                d0VarArr = com.facebook.soloader.c0.f25636d;
            }
            for (com.facebook.soloader.d0 d0Var : d0VarArr) {
                if (d0Var instanceof com.facebook.soloader.s) {
                    m2.j(TAG, " - ApkSoSource: " + ((com.facebook.soloader.s) d0Var).f25688f, null);
                } else {
                    m2.j(TAG, " - " + d0Var, null);
                }
            }
        } catch (Throwable th6) {
            m2.n(TAG, th6, "dumping SoLoader fail", new Object[0]);
        }
        dumpAppClassLoader();
    }

    public static String findLibraryPathByName(String str) {
        List<File> list = sAllNativeLibDirs;
        if (list.isEmpty()) {
            synchronized (list) {
                if (list.isEmpty()) {
                    list.addAll(getNativeLibraryDirectoriesCompat(Delivery.class.getClassLoader()));
                }
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            String strRecursiveFindLibraryPathByName = recursiveFindLibraryPathByName(str, it.next());
            if (!TextUtils.isEmpty(strRecursiveFindLibraryPathByName)) {
                return strRecursiveFindLibraryPathByName;
            }
        }
        return null;
    }

    public static String getAAbInfo() {
        if (isEnabled()) {
            throw null;
        }
        return "aab-disabled";
    }

    public static Future<?> getAssets(lz.a aVar) {
        m2.j(TAG, "#getAssets, isInstalled = " + isInstalled(), null);
        f fVar = new f();
        doRequest(new d(fVar, aVar));
        return fVar;
    }

    private static List<String> getDeps(String str) {
        return depsMap.get(str);
    }

    public static String getLastObbErrorInfo() {
        return !isEnabled() ? "aab-disabled" : r4.G().getString("delivery_request_status", "initial");
    }

    public static List<File> getNativeLibraryDirectoriesCompat(ClassLoader classLoader) {
        ArrayList arrayList;
        List<File> listA;
        List<File> list = null;
        try {
            m2.j(TAG, "classloader = " + classLoader + "   sourceDirectories:" + Arrays.toString(sourceDirectories(a3.f181960a)), null);
            int i16 = Build.VERSION.SDK_INT;
            if ((i16 != 25 || Build.VERSION.PREVIEW_SDK_INT == 0) && i16 <= 25) {
                try {
                    listA = g.a(classLoader);
                    list = listA;
                } catch (Throwable th6) {
                    m2.e(TAG, "v23 fail, sdk: %d, error: %s, try to fallback to V14", Integer.valueOf(Build.VERSION.SDK_INT), th6.getMessage());
                    arrayList = new ArrayList();
                    Object obj = ShareReflectUtil.findField(classLoader, "pathList").get(classLoader);
                    if (obj != null) {
                        File[] fileArr = (File[]) ShareReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
                        m2.j(TAG, "dumpV14: nativeLibraryDirectories", null);
                        if (fileArr != null) {
                            arrayList.addAll(Arrays.asList(fileArr));
                        }
                    }
                }
            } else {
                try {
                    arrayList = new ArrayList();
                    Object obj2 = ShareReflectUtil.findField(classLoader, "pathList").get(classLoader);
                    if (obj2 != null) {
                        List list2 = (List) ShareReflectUtil.findField(obj2, "nativeLibraryDirectories").get(obj2);
                        m2.j(TAG, "dumpV25: nativeLibraryDirectories", null);
                        if (list2 != null) {
                            arrayList.addAll(list2);
                        }
                    }
                    list = arrayList;
                } catch (Throwable th7) {
                    m2.e(TAG, "v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(Build.VERSION.SDK_INT), th7.getMessage());
                    listA = g.a(classLoader);
                }
            }
        } catch (Throwable th8) {
            m2.n(TAG, th8, "dumping fail", new Object[0]);
        }
        return list == null ? Collections.emptyList() : list;
    }

    public static Future<?> getSoLibDir(lz.g gVar) {
        throw new RuntimeException("Stub!");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void init(android.content.Context r5, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.expansions.Delivery.init(android.content.Context, java.util.Map, java.util.Map):void");
    }

    private static void injectClassLoaderContext(Context context) {
        com.facebook.soloader.d0[] d0VarArr;
        int i16;
        m2.j(TAG, "#injectClassLoaderContext", null);
        List<File> nativeLibraryDirectoriesCompat = getNativeLibraryDirectoriesCompat(Delivery.class.getClassLoader());
        if (!nativeLibraryDirectoriesCompat.isEmpty()) {
            try {
                m2.j(TAG, "collect SoLoader list", null);
                ArrayList arrayList = new ArrayList();
                boolean z16 = com.facebook.soloader.c0.f25633a;
                synchronized (com.facebook.soloader.c0.class) {
                    d0VarArr = com.facebook.soloader.c0.f25636d;
                }
                for (com.facebook.soloader.d0 d0Var : d0VarArr) {
                    if (d0Var instanceof com.facebook.soloader.s) {
                        arrayList.add(((com.facebook.soloader.s) d0Var).f25688f);
                    } else if ((d0Var instanceof com.facebook.soloader.f) || (d0Var instanceof com.facebook.soloader.d)) {
                        com.facebook.soloader.f fVar = d0Var instanceof com.facebook.soloader.f ? (com.facebook.soloader.f) d0Var : null;
                        if (d0Var instanceof com.facebook.soloader.d) {
                            fVar = ((com.facebook.soloader.d) d0Var).f25647c;
                        }
                        if (fVar != null) {
                            arrayList.add(fVar.f25651a);
                        }
                    }
                }
                m2.j(TAG, "inject SoLoader list", null);
                ArrayList arrayList2 = new ArrayList();
                for (File file : nativeLibraryDirectoriesCompat) {
                    if (!arrayList.contains(file)) {
                        if (file.getAbsolutePath().contains(".apk!/lib")) {
                            m2.j(TAG, "inject ApkSoSource: " + file, null);
                            String str = file.getAbsolutePath().substring(0, file.getAbsolutePath().indexOf(".apk!/lib")) + ".apk";
                            File file2 = new File(str);
                            if (!arrayList.contains(file2)) {
                                int iLastIndexOf = str.lastIndexOf("/");
                                int iLastIndexOf2 = str.lastIndexOf(".apk");
                                if (iLastIndexOf < 0 || (i16 = iLastIndexOf + 1) >= iLastIndexOf2) {
                                    m2.s(TAG, "invalid apkPath: " + str, null);
                                } else {
                                    arrayList2.add(new com.facebook.soloader.c(context, file2, str.substring(i16, iLastIndexOf2), 1));
                                }
                            }
                        } else if (file.isDirectory()) {
                            m2.j(TAG, "inject DirectorySoSource: " + file, null);
                            arrayList2.add(new com.facebook.soloader.f(file, 0));
                        } else {
                            m2.s(TAG, "inject fail, unknown so lib type: " + file, null);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    m2.j(TAG, "soSourceList is empty, skip inject", null);
                } else {
                    arrayList2.addAll(Arrays.asList(d0VarArr));
                    com.facebook.soloader.d0[] d0VarArr2 = (com.facebook.soloader.d0[]) arrayList2.toArray(new com.facebook.soloader.d0[0]);
                    synchronized (com.facebook.soloader.c0.class) {
                        com.facebook.soloader.c0.f25636d = d0VarArr2;
                    }
                }
            } catch (Throwable th6) {
                m2.n(TAG, th6, "injectClassLoaderContext fail", new Object[0]);
            }
        }
        dumping();
    }

    public static Future<?> install(lz.g gVar) {
        m2.j(TAG, "#install delivery, isInstalled = " + isInstalled(), null);
        f fVar = new f();
        doRequest(new c(fVar, gVar));
        return fVar;
    }

    public static boolean isEnabled() {
        return false;
    }

    public static boolean isInstalled() {
        if (isEnabled()) {
            throw null;
        }
        return true;
    }

    public static Future<?> loadLibrary(String str, lz.g gVar) {
        throw new RuntimeException("Stub!");
    }

    private static void loadLibraryFlattWithinDelivery(String str, boolean z16) {
        m2.j(TAG, "loadLibrary flatt, libName  = " + str + " recursive = " + z16, null);
        List<String> list = sLoadedLibs;
        synchronized (list) {
            if (list.contains(str)) {
                return;
            }
            String strFindLibraryPathByName = findLibraryPathByName(str);
            if (!TextUtils.isEmpty(strFindLibraryPathByName)) {
                m2.j(TAG, "loadLibraryFlatt with System#load, libName  = " + str, null);
                CsoLoader.g(strFindLibraryPathByName);
                synchronized (list) {
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                }
                return;
            }
            try {
                m2.j(TAG, "loadLibraryFlatt with SplitInstallHelper#loadLibrary, libName  = " + str, null);
                synchronized (list) {
                    if (!list.contains(str)) {
                        list.add(str);
                    }
                }
            } catch (UnsatisfiedLinkError e16) {
                m2.e(TAG, "SplitInstallHelper.loadLibrary fail, e = " + e16.getMessage(), null);
                try {
                    m2.j(TAG, "loadLibraryFlatt with ReLinker#loadLibrary, libName  = " + str, null);
                    dn5.f fVar = new dn5.f();
                    fVar.f215111d = true;
                    fVar.b(a3.f181960a, str, null, null);
                    List<String> list2 = sLoadedLibs;
                    synchronized (list2) {
                        if (!list2.contains(str)) {
                            list2.add(str);
                        }
                    }
                } catch (UnsatisfiedLinkError e17) {
                    m2.e(TAG, "ReLinker#loadLibrary fail, e = " + e17.getMessage(), null);
                    m2.j(TAG, "loadLibraryFlatt with System#loadLibrary, libName  = " + str, null);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/expansions/Delivery", "loadLibraryFlattWithinDelivery", "(Ljava/lang/String;Z)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    ie0.a.f(obj, "com/tencent/mm/plugin/expansions/Delivery", "loadLibraryFlattWithinDelivery", "(Ljava/lang/String;Z)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    List<String> list3 = sLoadedLibs;
                    synchronized (list3) {
                        if (!list3.contains(str)) {
                            list3.add(str);
                        }
                    }
                }
            }
        }
    }

    public static void loadLibraryImpl(String str, boolean z16) {
        m2.j(TAG, "loadLibraryImpl, libName  = " + str, null);
        List<String> deps = getDeps(str);
        if (deps != null && !deps.isEmpty()) {
            for (String str2 : deps) {
                if (!TextUtils.isEmpty(str2.trim())) {
                    try {
                        loadLibraryFlattWithinDelivery(str2.trim(), z16);
                    } catch (Throwable th6) {
                        m2.e(TAG, "loadLibrary subLib fail, e = " + th6.getMessage(), null);
                    }
                }
            }
        }
        loadLibraryFlattWithinDelivery(str, false);
    }

    public static void onAttachBaseContext(Context context) {
        checkInit();
        sAttachedContext = new WeakReference<>(context);
    }

    private static void preloadLibrary() {
        if (preloadSO || !j1.a()) {
            return;
        }
        preloadSO = true;
        ((t0) t0.f344539d).g(new a());
    }

    private static String recursiveFindLibraryPathByName(String str, File file) {
        File[] fileArrListFiles;
        if (file.isFile()) {
            if (file.getAbsolutePath().endsWith(ShareConstants.SO_PATH + str + ".so")) {
                return file.getAbsolutePath();
            }
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            String strRecursiveFindLibraryPathByName = recursiveFindLibraryPathByName(str, file2);
            if (!TextUtils.isEmpty(strRecursiveFindLibraryPathByName)) {
                return strRecursiveFindLibraryPathByName;
            }
        }
        return null;
    }

    public static Future<?> request() {
        m2.j(TAG, "#request delivery, isInstalled = " + isInstalled(), null);
        f fVar = new f();
        doRequest(new b(fVar));
        return fVar;
    }

    public static boolean requestSync(boolean z16) throws ExecutionException, InterruptedException {
        boolean z17;
        m2.j(TAG, "requestSync delivery, retryUntilSuccess = " + z16 + ", isInstalled = " + isInstalled(), null);
        if (isInstalled()) {
            return true;
        }
        checkInit();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i16 = 2000;
        int i17 = 0;
        do {
            try {
                m2.j(TAG, "requestSync, retryCount = " + i17, null);
                request().get();
            } catch (InterruptedException | ExecutionException e16) {
                m2.s(TAG, "#requestSync future wait fail, error = %s", e16.getMessage());
            }
            if (isInstalled() || !z16) {
                z17 = false;
            } else {
                i17++;
                try {
                    Thread.sleep(i16);
                } catch (InterruptedException unused) {
                }
                i16 = (int) (i16 * 1.5f);
                z17 = true;
            }
        } while (z17);
        m2.j("MicroMsg.exp.Expansions", "requestDeliverySync time consumed = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return isInstalled();
    }

    public static void saveDeliveryStatus(String str) {
        r4.G().putString("delivery_request_status", str);
    }

    private static String[] sourceDirectories(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public static AssetManager tryGetAssets() {
        if (isInstalled()) {
            return sBehavior.getAssets();
        }
        return null;
    }

    public static String tryGetSoLibDir() {
        if (!isInstalled()) {
            return null;
        }
        return sBehavior.a().getAbsolutePath() + File.separator;
    }

    public static boolean tryLoadLibrary(String str, boolean z16) {
        m2.j(TAG, "#tryLoadLibrary, isInstalled = " + isInstalled(), null);
        if (isInstalled()) {
            try {
                loadLibraryImpl(str, true);
                return true;
            } catch (Throwable th6) {
                m2.n(TAG, th6, "tryLoadLibrary fail", new Object[0]);
                if (z16) {
                    try {
                        m2.j(TAG, "try SoLoader at last, libName = " + str, null);
                        com.facebook.soloader.c0.e(str, 0);
                        return true;
                    } catch (Throwable th7) {
                        m2.n(TAG, th7, "SoLoader.loadLibrary fail", new Object[0]);
                    }
                }
            }
        } else {
            m2.s(TAG, "Delivery is not installed, libName = " + str, null);
        }
        return false;
    }

    public static void tryRetrieveDelivery(int i16) {
        try {
            String str = "content://com.google.android.finsky.FileProvider/dynamicsplits/" + i16 + "/delivery";
            m2.j(TAG, "#tryRetrieveDelivery, uri = " + str, null);
            ZipInputStream zipInputStream = new ZipInputStream(com.tencent.mm.sdk.platformtools.i.a().getContentResolver().openInputStream(Uri.parse(str)));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                }
                m2.j(TAG, " > zipEntry: " + nextEntry.getName(), null);
            }
        } catch (Throwable th6) {
            m2.n(TAG, th6, "tryRetrieveDelivery fail", new Object[0]);
        }
    }

    public static void updateLang(String str) {
        checkInit();
        if (!TextUtils.isEmpty(str)) {
            throw new RuntimeException("stub!");
        }
    }

    public static boolean isInstalled(String str) {
        return isInstalled();
    }
}
