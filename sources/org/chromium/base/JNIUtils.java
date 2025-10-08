package org.chromium.base;

import java.util.Map;
import org.chromium.build.annotations.MainDex;

@MainDex
/* loaded from: classes8.dex */
public class JNIUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "JNIUtils";
    private static ClassLoader sJniClassLoader;

    private static ClassLoader getSplitClassLoader(String str) {
        if (!str.isEmpty()) {
            boolean zIsIsolatedSplitInstalled = BundleUtils.isIsolatedSplitInstalled(str);
            Log.i(TAG, "Init JNI Classloader for %s. isInstalled=%b", str, Boolean.valueOf(zIsIsolatedSplitInstalled));
            if (zIsIsolatedSplitInstalled) {
                return BundleUtils.getOrCreateSplitClassLoader(str);
            }
        }
        ClassLoader classLoader = sJniClassLoader;
        return classLoader != null ? classLoader : JNIUtils.class.getClassLoader();
    }

    public static void setClassLoader(ClassLoader classLoader) {
        sJniClassLoader = classLoader;
    }

    public static <K, V> void splitMap(Map<K, V> map, K[] kArr, V[] vArr) {
        int i16 = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            kArr[i16] = entry.getKey();
            vArr[i16] = entry.getValue();
            i16++;
        }
    }
}
