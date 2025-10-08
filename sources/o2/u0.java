package o2;

import java.util.Map;

/* loaded from: classes12.dex */
public abstract class u0 {
    public static t0 a(w0 w0Var, int i16, int i17, Map alignmentLines, di5.l placementBlock) {
        kotlin.jvm.internal.o.g(alignmentLines, "alignmentLines");
        kotlin.jvm.internal.o.g(placementBlock, "placementBlock");
        return new v0(i16, i17, alignmentLines, w0Var, placementBlock);
    }

    public static /* synthetic */ t0 b(w0 w0Var, int i16, int i17, Map map, di5.l lVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i18 & 4) != 0) {
            map = ph5.q0.f327432d;
        }
        return w0Var.R(i16, i17, map, lVar);
    }
}
