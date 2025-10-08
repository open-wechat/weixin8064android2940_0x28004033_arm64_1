package com.tencent.mm.audio.mix.jni;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class SilkResampleJni {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("wechataudiosilk");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/audio/mix/jni/SilkResampleJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/audio/mix/jni/SilkResampleJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native int clearResample(String str);

    public static native int clearResampleAll();

    public static native int initResample(String str, int i16, int i17);

    public static native int resamplePcm(String str, int i16, int i17, short[] sArr, int i18, short[] sArr2);
}
