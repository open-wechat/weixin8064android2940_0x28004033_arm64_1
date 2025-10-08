package e;

import com.tencent.cso.CsoLoader;
import g.b;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f217639a = 0;

    static {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("httpdns");
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "a/a/a/a/c/c/a", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "a/a/a/a/c/c/a", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        } catch (Throwable unused) {
            b.e("Load dns so failed", new Object[0]);
        }
    }
}
