package b32;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Map f11535a = Collections.synchronizedMap(new HashMap());

    public c() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public final s1 a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        s1 s1Var = (s1) this.f11535a.get(key);
        if (s1Var != null) {
            return s1Var.y0();
        }
        return null;
    }
}
