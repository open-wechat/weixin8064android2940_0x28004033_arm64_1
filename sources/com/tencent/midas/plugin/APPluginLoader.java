package com.tencent.midas.plugin;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.data.APPluginReportManager;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class APPluginLoader {
    private static final HashMap<String, DexClassLoader> sClassLoaderMap = new HashMap<>();
    private static DexClassLoader parentClassLoader = null;

    public static synchronized ClassLoader getClassLoader(String str, String str2) {
        return sClassLoaderMap.get(str + "_" + str2);
    }

    public static synchronized ClassLoader getOrCreateClassLoader(Context context, String str) {
        DexClassLoader orCreateClassLoaderByPath;
        orCreateClassLoaderByPath = getOrCreateClassLoaderByPath(context, str, APPluginInstallerAndUpdater.getInstallPath(context, str).getCanonicalPath());
        APLog.d("APPluginStatic", "getClassLoader getOrCreateClassLoader midasClassLoader: " + orCreateClassLoaderByPath.hashCode());
        return orCreateClassLoaderByPath;
    }

    public static synchronized DexClassLoader getOrCreateClassLoaderByPath(Context context, String str, String str2) {
        String mD5FromPath = APPluginUtils.getMD5FromPath(str2);
        String str3 = str + "_" + mD5FromPath;
        HashMap<String, DexClassLoader> map = sClassLoaderMap;
        DexClassLoader dexClassLoader = map.get(str3);
        APLog.d("APPluginStatic", "getOrCreateClassLoader apkFilePath: " + str2 + ", MD5: " + mD5FromPath + ", key: " + str3 + ", dexClassLoader: " + dexClassLoader);
        if (dexClassLoader != null) {
            return dexClassLoader;
        }
        try {
            if (!APPluginChecker.isPluginValid(str2, mD5FromPath)) {
                APLog.e("APPluginStatic", "getOrCreateClassLoader isPluginValid false");
                return null;
            }
            String canonicalPath = APPluginConfig.getOptimizedDexPath(context).getCanonicalPath();
            long jCurrentTimeMillis = System.currentTimeMillis();
            APPluginUtils.extractLibs(str2, APPluginConfig.getLibPath(context).getCanonicalPath());
            APPluginReportManager.getInstance().insertTimeDataEx(Thread.currentThread().getName(), APPluginReportManager.MIDASPLUGIN_TIMENAME_UNZIP_SO, jCurrentTimeMillis);
            String canonicalPath2 = APPluginConfig.getLibPath(context).getCanonicalPath();
            DexClassLoader dexClassLoader2 = parentClassLoader != null ? new DexClassLoader(str2, canonicalPath, canonicalPath2, parentClassLoader) : new DexClassLoader(str2, canonicalPath, canonicalPath2, context.getClassLoader());
            APLog.d("APPluginStatic", "getOrCreateClassLoader new DexClassLoader cache: " + canonicalPath + " libDir: " + canonicalPath2);
            map.put(str3, dexClassLoader2);
            return dexClassLoader2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized void preCreateClassLoaderByPath(Context context) {
        String str = "";
        String canonicalPath = "";
        File pluginPath = APPluginConfig.getPluginPath(context);
        if (pluginPath != null) {
            File[] fileArrListFiles = pluginPath.listFiles();
            int i16 = 0;
            while (true) {
                if (i16 >= fileArrListFiles.length) {
                    break;
                }
                File file = fileArrListFiles[i16];
                if (file.getName().startsWith("MidasPay")) {
                    file.setReadOnly();
                    str = "MidasPay";
                    canonicalPath = file.getCanonicalPath();
                    break;
                }
                i16++;
            }
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(canonicalPath)) {
            getOrCreateClassLoaderByPath(context, str, canonicalPath);
        }
    }

    public static void release() {
        sClassLoaderMap.clear();
    }

    public static void setParentClassLoader(DexClassLoader dexClassLoader) {
        parentClassLoader = dexClassLoader;
    }
}
