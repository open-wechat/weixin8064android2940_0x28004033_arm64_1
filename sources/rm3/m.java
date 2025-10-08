package rm3;

import com.tencent.mm.vfs.q7;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: a */
    public static final m f347136a = new m();

    /* renamed from: b */
    public static final String f347137b = vj0.b.h() + "so_res";

    /* renamed from: c */
    public static final String f347138c = q7.b("rtos_watch_so") + "/so_res";

    public final String a(String soName, String patchId) {
        o.g(soName, "soName");
        o.g(patchId, "patchId");
        return f347138c + '/' + soName + '/' + patchId + "/lib" + soName + ".so";
    }

    public final String b(String soName, String patchId) {
        o.g(soName, "soName");
        o.g(patchId, "patchId");
        return f347138c + '/' + soName + '/' + patchId + '/';
    }

    public final String c(String soName) {
        o.g(soName, "soName");
        return f347138c + '/' + soName + '/';
    }
}
