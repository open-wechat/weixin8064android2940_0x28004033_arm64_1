package vg5;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f381542a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f381543b;

    static {
        f fVar = new f();
        f381542a = fVar;
        fVar.a();
    }

    public final boolean a() {
        if (!f381543b) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("singscore");
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tme/karaoke/lib_singscore/SingScoreContext", "loadLibrary", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                ie0.a.f(obj, "com/tme/karaoke/lib_singscore/SingScoreContext", "loadLibrary", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                f381543b = true;
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }
        return f381543b;
    }
}
