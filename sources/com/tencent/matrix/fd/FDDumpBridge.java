package com.tencent.matrix.fd;

import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import vi.j;

/* loaded from: classes11.dex */
public class FDDumpBridge {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f34044a;

    static {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("matrix-fd");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/matrix/fd/FDDumpBridge", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            a.f(obj, "com/tencent/matrix/fd/FDDumpBridge", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            f34044a = true;
        } catch (Throwable th6) {
            j.d("FDDumpBridge", th6, "", new Object[0]);
            f34044a = false;
        }
    }

    public static native int getFDLimit();

    public static native String getFdPathNameNative(String str);

    public static native long getInodesFreeCount();

    public static native long getInodesTotalCount();

    public static native void testOverflow();
}
