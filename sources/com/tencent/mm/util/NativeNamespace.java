package com.tencent.mm.util;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class NativeNamespace {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("wechatnativeutils");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/util/NativeNamespace", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/util/NativeNamespace", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private static native int nativeResetNamespace();
}
