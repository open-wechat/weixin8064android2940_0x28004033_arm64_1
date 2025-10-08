package com.tencent.mm.patchligthdiff.hdiff;

import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class HPatch {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("hpatchz");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/patchligthdiff/hdiff/HPatch", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/patchligthdiff/hdiff/HPatch", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native int patch(String str, String str2, String str3, long j16);
}
