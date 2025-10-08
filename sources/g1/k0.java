package g1;

import j1.g3;
import j1.n1;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g3 f234859a = n1.b(null, j0.f234853d, 1, null);

    public static final boolean a(i0 i0Var, long j16) {
        Map mapA;
        if (i0Var == null || (mapA = i0Var.a()) == null) {
            return false;
        }
        return mapA.containsKey(Long.valueOf(j16));
    }
}
