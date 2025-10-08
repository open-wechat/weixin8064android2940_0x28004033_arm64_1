package com.luggage.desensitization;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class DesensitizationJni {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android_desensitization");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/luggage/desensitization/DesensitizationJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/luggage/desensitization/DesensitizationJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private native String nativeStrDesensitizeDetectedContentWithMask(String str, int i16, int i17);

    private native String nativeStrDesensitizeWithMask(String str, int i16, int i17);

    public String a(String str, int i16, int i17) {
        return nativeStrDesensitizeDetectedContentWithMask(str, i16, i17);
    }
}
