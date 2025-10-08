package com.tencent.skyline.jni;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class SkylineLibraryLoader {
    private static ISkylineLibraryLoader DEFAULT;
    private static ISkylineLibraryLoader sSkylineLibraryLoader;

    static {
        ISkylineLibraryLoader iSkylineLibraryLoader = new ISkylineLibraryLoader() { // from class: com.tencent.skyline.jni.SkylineLibraryLoader.1
            private byte _hellAccFlag_;

            @Override // com.tencent.skyline.jni.ISkylineLibraryLoader
            public boolean afterLoad() {
                return false;
            }

            @Override // com.tencent.skyline.jni.ISkylineLibraryLoader
            public boolean beforeLoad() {
                return false;
            }

            @Override // com.tencent.skyline.jni.ISkylineLibraryLoader
            public boolean load(String str) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/tencent/skyline/jni/SkylineLibraryLoader$1", "load", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    CsoLoader.e((String) arrayList.get(0));
                    a.f(obj, "com/tencent/skyline/jni/SkylineLibraryLoader$1", "load", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                    return true;
                } catch (Exception e16) {
                    String.format("%s load fail %s", str, e16);
                    return true;
                }
            }
        };
        DEFAULT = iSkylineLibraryLoader;
        sSkylineLibraryLoader = iSkylineLibraryLoader;
    }

    public static void afterLoad() {
        sSkylineLibraryLoader.afterLoad();
    }

    public static void beforeLoad() {
        sSkylineLibraryLoader.beforeLoad();
    }

    public static void initLibraryLoader(ISkylineLibraryLoader iSkylineLibraryLoader) {
        sSkylineLibraryLoader = iSkylineLibraryLoader;
    }

    public static void initXWebLibraryLoader(ISkylineLibraryLoader iSkylineLibraryLoader) {
        sSkylineLibraryLoader = iSkylineLibraryLoader;
    }

    public static boolean load(String str) {
        return sSkylineLibraryLoader.load(str);
    }
}
