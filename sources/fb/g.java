package fb;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class g implements c {
    @Override // fb.c
    public void load(String libName) {
        o.g(libName, "libName");
        ArrayList arrayList = new ArrayList();
        arrayList.add(libName);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/luggage/trace/TraceLoader$mLoaderDelegate$1", "load", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/luggage/trace/TraceLoader$mLoaderDelegate$1", "load", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
