package hj5;

import kk5.x2;
import kotlin.jvm.internal.o;
import ph5.o1;
import ti5.e2;

/* loaded from: classes14.dex */
public abstract class b {
    public static a a(x2 x2Var, boolean z16, boolean z17, e2 e2Var, int i16, Object obj) {
        boolean z18 = (i16 & 1) != 0 ? false : z16;
        boolean z19 = (i16 & 2) != 0 ? false : z17;
        if ((i16 & 4) != 0) {
            e2Var = null;
        }
        o.g(x2Var, "<this>");
        return new a(x2Var, null, z19, z18, e2Var != null ? o1.a(e2Var) : null, null, 34, null);
    }
}
