package com.tenpay.ndk;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class FitHkWxLibraryLoader {
    private static ILoader sLoaderImpl = ILoader.DEFAULT;

    public interface ILoader {
        public static final ILoader DEFAULT = new ILoader() { // from class: com.tenpay.ndk.FitHkWxLibraryLoader.ILoader.1
            private byte _hellAccFlag_;

            @Override // com.tenpay.ndk.FitHkWxLibraryLoader.ILoader
            public void loadLibrary(String str) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tenpay/ndk/FitHkWxLibraryLoader$ILoader$1", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                a.f(obj, "com/tenpay/ndk/FitHkWxLibraryLoader$ILoader$1", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            }
        };

        void loadLibrary(String str);
    }

    public static void load(String str) {
        sLoaderImpl.loadLibrary(str);
    }

    public static void setLoader(ILoader iLoader) {
        if (iLoader == null) {
            sLoaderImpl = ILoader.DEFAULT;
        } else {
            sLoaderImpl = iLoader;
        }
    }
}
