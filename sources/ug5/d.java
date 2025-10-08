package ug5;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f372933a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f372934b;

    static {
        d dVar = new d();
        f372933a = dVar;
        dVar.a();
    }

    public final boolean a() {
        if (!f372934b) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("singreverb");
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tme/karaoke/lib_singreverb/SingReverbContext", "loadLibrary", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                CsoLoader.e((String) arrayList.get(0));
                ie0.a.f(obj, "com/tme/karaoke/lib_singreverb/SingReverbContext", "loadLibrary", "()Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                f372934b = true;
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }
        return f372934b;
    }
}
