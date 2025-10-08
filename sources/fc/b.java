package fc;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements a {
    @Override // fc.a
    public void loadLibrary(String name) {
        o.g(name, "name");
        ArrayList arrayList = new ArrayList();
        arrayList.add(name);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/gameaccelerate/LoadDelegate$delegate$1", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/gameaccelerate/LoadDelegate$delegate$1", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
