package tt;

import android.content.Context;
import java.util.Map;
import sg1.s1;

/* loaded from: classes9.dex */
public interface v extends bv4.m {
    static void c8(v vVar, Context context, c0 route, Map map, int i16, Object obj) throws IllegalAccessException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPage");
        }
        if ((i16 & 4) != 0) {
            map = null;
        }
        s1 s1Var = (s1) vVar;
        s1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(route, "route");
        s1Var.aa(true);
        s1Var.ya(context, route, map);
    }
}
