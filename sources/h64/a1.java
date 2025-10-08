package h64;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class a1 {
    public static final e64.j0 a(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e64.j0 j0Var = (e64.j0) it.next();
            z0 z0Var = z0.f259495a;
            String str = j0Var.f219189d;
            boolean z16 = true;
            if (z0.f259496b.get(str) == null) {
                if (str != null) {
                    Iterator it5 = ((zq.e) ((zq.c) zq.g.f(s44.r0.class)).all()).iterator();
                    while (it5.hasNext()) {
                        if (((zq.q) it5.next()).hasKey(str)) {
                            break;
                        }
                    }
                    z16 = false;
                } else {
                    z16 = false;
                }
            }
            if (z16) {
                return j0Var;
            }
        }
        return null;
    }
}
