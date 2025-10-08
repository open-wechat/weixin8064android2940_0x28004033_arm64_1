package eo;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class a0 extends b0 {
    public a0(x xVar) {
        super(null);
    }

    @Override // eo.b0
    public void b(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/compatible/util/LoadLibrary$LibraryLoader$SystemImpl", "loadByName", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        System.loadLibrary((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/compatible/util/LoadLibrary$LibraryLoader$SystemImpl", "loadByName", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    @Override // eo.b0
    public String c(String str) {
        System.load(str);
        return str;
    }

    @Override // eo.b0
    public String d(String str) {
        return str;
    }
}
