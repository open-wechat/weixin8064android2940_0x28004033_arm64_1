package kj5;

import java.util.Set;
import ph5.q1;

/* loaded from: classes14.dex */
public abstract class h1 {
    public static final Object a(Set set, Object obj, Object obj2, Object obj3, boolean z16) {
        if (!z16) {
            if (obj3 != null) {
                set = ph5.n0.V0(q1.h(set, obj3));
            }
            return ph5.n0.y0(set);
        }
        Object obj4 = set.contains(obj) ? obj : set.contains(obj2) ? obj2 : null;
        if (kotlin.jvm.internal.o.b(obj4, obj) && kotlin.jvm.internal.o.b(obj3, obj2)) {
            return null;
        }
        return obj3 == null ? obj4 : obj3;
    }
}
