package s7;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class c implements b {
    @Override // s7.b
    public boolean a(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/facebook/soloader/nativeloader/SystemDelegate", "loadLibrary", "(Ljava/lang/String;I)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/facebook/soloader/nativeloader/SystemDelegate", "loadLibrary", "(Ljava/lang/String;I)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        return true;
    }
}
