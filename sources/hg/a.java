package hg;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class a implements c {
    @Override // hg.c
    public String a(String libName) {
        o.g(libName, "libName");
        w7.g.f389486a.d("MagicBrush.Util", "hy: try find lib path " + libName + " with dummy imp", new Object[0]);
        return "";
    }

    @Override // hg.c
    public void loadLibrary(String libName) {
        o.g(libName, "libName");
        w7.g.f389486a.d("MagicBrush.Util", "System.loadLibrary " + libName + " null", new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(libName);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/magicbrush/utils/Util", "loadLibrary", "(Ljava/lang/String;Ljava/lang/ClassLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/magicbrush/utils/Util", "loadLibrary", "(Ljava/lang/String;Ljava/lang/ClassLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
