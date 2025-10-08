package com.tencent.mm.cso.log;

import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class CsoLog {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cso.log");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/cso/log/CsoLog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/cso/log/CsoLog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native long getLogEnginePointer();

    public static native boolean startXLogEngine(String str);
}
