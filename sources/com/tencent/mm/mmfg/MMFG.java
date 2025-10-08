package com.tencent.mm.mmfg;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class MMFG {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("opencv_world");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("XNet");
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList2.get(0));
        a.f(obj2, "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("MMFG");
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        a.d(obj3, arrayList3.toArray(), "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList3.get(0));
        a.f(obj3, "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add("MMFGJNI");
        Object obj4 = new Object();
        Collections.reverse(arrayList4);
        a.d(obj4, arrayList4.toArray(), "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList4.get(0));
        a.f(obj4, "com/tencent/mm/mmfg/MMFG", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native String nGetImageHash(Buffer buffer, int i16, int i17);

    public static native String nGetImagePDQHash(Buffer buffer, int i16, int i17);

    public static native long nInit(String str, String str2);

    public static native float[] nProcess(long j16, Buffer buffer, int i16, int i17);

    public static native void nRelease(long j16);
}
