package dn5;

import com.tencent.cso.CsoLoader;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class j implements b {
    public void a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "org/extra/relinker/c", "a", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "org/extra/relinker/c", "a", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public String b(String str) {
        return (str.startsWith(ShareConstants.SO_PATH) && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }
}
