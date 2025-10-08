package uj5;

import java.io.Serializable;
import java.util.Collections;

/* loaded from: classes14.dex */
public abstract class v extends c implements Serializable {
    public v(p pVar) {
    }

    public static u b(h0 h0Var, h0 h0Var2, x xVar, int i16, g1 g1Var, boolean z16, Class cls) {
        return new u(h0Var, Collections.emptyList(), h0Var2, new t(xVar, i16, g1Var, true, z16), cls);
    }

    public static u c(h0 h0Var, Object obj, h0 h0Var2, x xVar, int i16, g1 g1Var, Class cls) {
        return new u(h0Var, obj, h0Var2, new t(xVar, i16, g1Var, false, false), cls);
    }
}
