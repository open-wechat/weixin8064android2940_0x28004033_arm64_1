package com.tencent.wcdb.base;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class CppObject implements CppObjectConvertible {
    private byte _hellAccFlag_;
    protected long cppObj = 0;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("WCDB");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/wcdb/base/CppObject", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/wcdb/base/CppObject", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static long get(CppObject cppObject) {
        if (cppObject == null) {
            return 0L;
        }
        return cppObject.cppObj;
    }

    public static native void releaseCPPObject(long j16);

    @Override // com.tencent.wcdb.base.CppObjectConvertible
    public CppObject asCppObject() {
        return this;
    }

    public void finalize() throws Throwable {
        long j16 = this.cppObj;
        this.cppObj = 0L;
        if (j16 != 0) {
            releaseCPPObject(j16);
        }
        super.finalize();
    }

    public static long get(CppObjectConvertible cppObjectConvertible) {
        if (cppObjectConvertible == null) {
            return 0L;
        }
        return cppObjectConvertible.asCppObject().cppObj;
    }
}
