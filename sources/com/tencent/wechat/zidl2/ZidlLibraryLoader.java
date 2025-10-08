package com.tencent.wechat.zidl2;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ZidlLibraryLoader {
    private static final ZidlLibraryLoader instance = new ZidlLibraryLoader();
    private byte _hellAccFlag_;
    private boolean allInOneSo = true;

    public static ZidlLibraryLoader getInstance() {
        return instance;
    }

    public void loadLibrary(String str, String str2) {
        if (this.allInOneSo) {
            str = str2;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("zidl2");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/wechat/zidl2/ZidlLibraryLoader", "loadLibrary", "(Ljava/lang/String;Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/wechat/zidl2/ZidlLibraryLoader", "loadLibrary", "(Ljava/lang/String;Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(str);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/wechat/zidl2/ZidlLibraryLoader", "loadLibrary", "(Ljava/lang/String;Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList2.get(0));
        a.f(obj2, "com/tencent/wechat/zidl2/ZidlLibraryLoader", "loadLibrary", "(Ljava/lang/String;Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public void setLibLoadMode(boolean z16) {
        this.allInOneSo = z16;
    }
}
