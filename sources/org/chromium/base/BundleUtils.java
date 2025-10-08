package org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.chromium.build.BuildConfig;

/* loaded from: classes11.dex */
public class BundleUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String LOADED_SPLITS_KEY = "split_compat_loaded_splits";
    private static final String TAG = "BundleUtils";
    private static Boolean sIsBundle;
    private static SplitCompatClassLoader sSplitCompatClassLoaderInstance;
    private static ArrayList<String> sSplitsToRestore;
    private static final Object sSplitLock = new Object();
    private static final ArrayMap<String, ClassLoader> sCachedClassLoaders = new ArrayMap<>();
    private static final Map<String, ClassLoader> sInflationClassLoaders = Collections.synchronizedMap(new ArrayMap());

    public static class SplitCompatClassLoader extends ClassLoader {
        private static final String TAG = "SplitCompatClassLoader";

        public SplitCompatClassLoader() {
            super(ContextUtils.getApplicationContext().getClassLoader());
            Log.i(TAG, "Splits: %s", BundleUtils.sSplitsToRestore);
        }

        private Class<?> checkSplitsClassLoaders(String str) {
            Iterator it = BundleUtils.sInflationClassLoaders.values().iterator();
            while (it.hasNext()) {
                try {
                    return ((ClassLoader) it.next()).loadClass(str);
                } catch (ClassNotFoundException unused) {
                }
            }
            return null;
        }

        private void restoreSplitsClassLoaders() {
            Iterator it = BundleUtils.sSplitsToRestore.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!BundleUtils.sInflationClassLoaders.containsKey(str)) {
                    BundleUtils.registerSplitClassLoaderForInflation(str);
                }
            }
            BundleUtils.sSplitsToRestore = null;
        }

        @Override // java.lang.ClassLoader
        public Class<?> findClass(String str) throws ClassNotFoundException {
            Class<?> clsCheckSplitsClassLoaders = checkSplitsClassLoaders(str);
            if (clsCheckSplitsClassLoaders != null) {
                return clsCheckSplitsClassLoaders;
            }
            if (!str.startsWith("android.")) {
                if (BundleUtils.sSplitsToRestore != null) {
                    restoreSplitsClassLoaders();
                    Class<?> clsCheckSplitsClassLoaders2 = checkSplitsClassLoaders(str);
                    if (clsCheckSplitsClassLoaders2 != null) {
                        return clsCheckSplitsClassLoaders2;
                    }
                }
                Log.w(TAG, "No class %s amongst %s", str, TextUtils.join("\n", BundleUtils.sInflationClassLoaders.keySet()));
            }
            throw new ClassNotFoundException(str);
        }
    }

    public static boolean canLoadClass(ClassLoader classLoader, String str) throws ClassNotFoundException {
        try {
            Class.forName(str, false, classLoader);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static void checkContextClassLoader(Context context, Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ClassLoader classLoader = activity.getClass().getClassLoader();
        if (classLoader != context.getClassLoader()) {
            Log.w(TAG, "Mismatched ClassLoaders between Activity and context (fixing): %s", activity.getClass());
            replaceClassLoader(context, classLoader);
        }
    }

    public static Context createContextForInflation(Context context, String str) {
        if (!isIsolatedSplitInstalled(str)) {
            return context;
        }
        final ClassLoader classLoaderRegisterSplitClassLoaderForInflation = registerSplitClassLoaderForInflation(str);
        return new ContextWrapper(context) { // from class: org.chromium.base.BundleUtils.1
            @Override // android.content.ContextWrapper, android.content.Context
            public ClassLoader getClassLoader() {
                return classLoaderRegisterSplitClassLoaderForInflation;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public Object getSystemService(String str2) {
                Object systemService = super.getSystemService(str2);
                return "layout_inflater".equals(str2) ? ((LayoutInflater) systemService).cloneInContext(this) : systemService;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f A[Catch: all -> 0x0096, TryCatch #0 {, blocks: (B:24:0x0051, B:26:0x0057, B:27:0x0067, B:29:0x006f, B:31:0x0079, B:34:0x0085, B:32:0x007d), top: B:46:0x0051, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d A[Catch: all -> 0x0096, TryCatch #0 {, blocks: (B:24:0x0051, B:26:0x0057, B:27:0x0067, B:29:0x006f, B:31:0x0079, B:34:0x0085, B:32:0x007d), top: B:46:0x0051, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.content.Context createIsolatedSplitContext(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "Android.IsolatedSplits.ClassLoaderReplaced."
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 >= r2) goto L9
            return r7
        L9:
            boolean r1 = isApplicationContext(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            if (r1 == 0) goto L14
            android.content.Context r7 = org.chromium.base.compat.ApiHelperForO.createContextForSplit(r7, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            goto L1e
        L14:
            java.lang.Object r1 = getSplitContextLock()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            monitor-enter(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            android.content.Context r7 = org.chromium.base.compat.ApiHelperForO.createContextForSplit(r7, r8)     // Catch: java.lang.Throwable -> L99
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L99
        L1e:
            java.lang.ClassLoader r1 = r7.getClassLoader()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            java.lang.ClassLoader r1 = r1.getParent()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            android.content.Context r2 = org.chromium.base.ContextUtils.getApplicationContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            boolean r3 = isolatedSplitsEnabled()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            r4 = 1
            if (r3 == 0) goto L4b
            java.lang.Class<org.chromium.base.BundleUtils> r3 = org.chromium.base.BundleUtils.class
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            boolean r3 = r1.equals(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            if (r3 != 0) goto L4b
            if (r2 == 0) goto L4b
            java.lang.ClassLoader r3 = r2.getClassLoader()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            boolean r1 = r1.equals(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            if (r1 != 0) goto L4b
            r1 = r4
            goto L4c
        L4b:
            r1 = 0
        L4c:
            android.util.ArrayMap<java.lang.String, java.lang.ClassLoader> r3 = org.chromium.base.BundleUtils.sCachedClassLoaders     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            monitor-enter(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            if (r1 == 0) goto L67
            boolean r5 = r3.containsKey(r8)     // Catch: java.lang.Throwable -> L96
            if (r5 != 0) goto L67
            java.lang.String r5 = getSplitApkPath(r8)     // Catch: java.lang.Throwable -> L96
            dalvik.system.PathClassLoader r6 = new dalvik.system.PathClassLoader     // Catch: java.lang.Throwable -> L96
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L96
            r6.<init>(r5, r2)     // Catch: java.lang.Throwable -> L96
            r3.put(r8, r6)     // Catch: java.lang.Throwable -> L96
        L67:
            java.lang.Object r2 = r3.get(r8)     // Catch: java.lang.Throwable -> L96
            java.lang.ClassLoader r2 = (java.lang.ClassLoader) r2     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto L7d
            java.lang.ClassLoader r5 = r7.getClassLoader()     // Catch: java.lang.Throwable -> L96
            boolean r5 = r2.equals(r5)     // Catch: java.lang.Throwable -> L96
            if (r5 != 0) goto L84
            replaceClassLoader(r7, r2)     // Catch: java.lang.Throwable -> L96
            goto L85
        L7d:
            java.lang.ClassLoader r2 = r7.getClassLoader()     // Catch: java.lang.Throwable -> L96
            r3.put(r8, r2)     // Catch: java.lang.Throwable -> L96
        L84:
            r4 = r1
        L85:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            r1.<init>(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            r1.append(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            java.lang.String r8 = r1.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            org.chromium.base.metrics.RecordHistogram.recordBooleanHistogram(r8, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
            return r7
        L96:
            r7 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L96
            throw r7     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
        L99:
            r7 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L99
            throw r7     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9c
        L9c:
            r7 = move-exception
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.base.BundleUtils.createIsolatedSplitContext(android.content.Context, java.lang.String):android.content.Context");
    }

    public static String getNativeLibraryPath(String str, String str2) {
        StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
        try {
            String strFindLibrary = ((BaseDexClassLoader) BundleUtils.class.getClassLoader()).findLibrary(str);
            if (strFindLibrary != null) {
                if (strictModeContextAllowDiskReads != null) {
                    strictModeContextAllowDiskReads.close();
                }
                return strFindLibrary;
            }
            ClassLoader classLoader = ContextUtils.getApplicationContext().getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                strFindLibrary = ((BaseDexClassLoader) classLoader).findLibrary(str);
            } else if (classLoader instanceof WrappedClassLoader) {
                strFindLibrary = ((WrappedClassLoader) classLoader).findLibrary(str);
            }
            if (strFindLibrary != null) {
                if (strictModeContextAllowDiskReads != null) {
                    strictModeContextAllowDiskReads.close();
                }
                return strFindLibrary;
            }
            String splitApkLibraryPath = getSplitApkLibraryPath(str, str2);
            if (strictModeContextAllowDiskReads != null) {
                strictModeContextAllowDiskReads.close();
            }
            return splitApkLibraryPath;
        } catch (Throwable th6) {
            if (strictModeContextAllowDiskReads != null) {
                try {
                    strictModeContextAllowDiskReads.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static ClassLoader getOrCreateSplitClassLoader(String str) {
        ClassLoader classLoader;
        ArrayMap<String, ClassLoader> arrayMap = sCachedClassLoaders;
        synchronized (arrayMap) {
            classLoader = arrayMap.get(str);
        }
        if (classLoader == null) {
            createIsolatedSplitContext(ContextUtils.getApplicationContext(), str);
            synchronized (arrayMap) {
                classLoader = arrayMap.get(str);
            }
        }
        return classLoader;
    }

    private static String getSplitApkLibraryPath(String str, String str2) {
        String splitApkPath;
        if (Build.VERSION.SDK_INT < 26 || (splitApkPath = getSplitApkPath(str2)) == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = ContextUtils.getApplicationContext().getApplicationInfo();
            return splitApkPath + "!/lib/" + ((String) applicationInfo.getClass().getField("primaryCpuAbi").get(applicationInfo)) + "/" + System.mapLibraryName(str);
        } catch (ReflectiveOperationException e16) {
            throw new RuntimeException(e16);
        }
    }

    private static String getSplitApkPath(String str) {
        int iBinarySearch;
        ApplicationInfo applicationInfo = ContextUtils.getApplicationContext().getApplicationInfo();
        String[] strArr = applicationInfo.splitNames;
        if (strArr != null && (iBinarySearch = Arrays.binarySearch(strArr, str)) >= 0) {
            return applicationInfo.splitSourceDirs[iBinarySearch];
        }
        return null;
    }

    public static ClassLoader getSplitCompatClassLoader() {
        if (sSplitCompatClassLoaderInstance == null) {
            sSplitCompatClassLoaderInstance = new SplitCompatClassLoader();
        }
        return sSplitCompatClassLoaderInstance;
    }

    public static Object getSplitContextLock() {
        return sSplitLock;
    }

    private static boolean isApplicationContext(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Application) {
                return true;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return false;
    }

    public static boolean isBundle() {
        if (BuildConfig.BUNDLES_SUPPORTED) {
            return sIsBundle.booleanValue();
        }
        return false;
    }

    public static boolean isBundleForNative() {
        return isBundle();
    }

    public static boolean isIsolatedSplitInstalled(String str) {
        return Build.VERSION.SDK_INT >= 26 && getSplitApkPath(str) != null;
    }

    public static boolean isolatedSplitsEnabled() {
        return BuildConfig.ISOLATED_SPLITS_ENABLED;
    }

    public static Object newInstance(Context context, String str) {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext != null && canLoadClass(applicationContext.getClassLoader(), str)) {
            context = applicationContext;
        }
        try {
            return context.getClassLoader().loadClass(str).newInstance();
        } catch (ReflectiveOperationException e16) {
            throw new RuntimeException(e16);
        }
    }

    public static ClassLoader registerSplitClassLoaderForInflation(String str) {
        ClassLoader orCreateSplitClassLoader = getOrCreateSplitClassLoader(str);
        sInflationClassLoaders.put(str, orCreateSplitClassLoader);
        return orCreateSplitClassLoader;
    }

    public static void replaceClassLoader(Context context, ClassLoader classLoader) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        try {
            Field declaredField = context.getClass().getDeclaredField("mClassLoader");
            declaredField.setAccessible(true);
            declaredField.set(context, classLoader);
        } catch (ReflectiveOperationException e16) {
            throw new RuntimeException("Error setting ClassLoader.", e16);
        }
    }

    public static void resetForTesting() {
        sIsBundle = null;
        sCachedClassLoaders.clear();
        sInflationClassLoaders.clear();
        sSplitCompatClassLoaderInstance = null;
        sSplitsToRestore = null;
    }

    public static void restoreLoadedSplits(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        sSplitsToRestore = bundle.getStringArrayList(LOADED_SPLITS_KEY);
    }

    public static void saveLoadedSplits(Bundle bundle) {
        bundle.putStringArrayList(LOADED_SPLITS_KEY, new ArrayList<>(sInflationClassLoaders.keySet()));
    }

    public static void setIsBundle(boolean z16) {
        sIsBundle = Boolean.valueOf(z16);
    }
}
