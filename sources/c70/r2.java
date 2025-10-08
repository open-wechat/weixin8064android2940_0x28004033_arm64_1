package c70;

import java.util.Map;

/* loaded from: classes11.dex */
public interface r2 extends bv4.m, com.tencent.mm.matrix.j {
    static /* synthetic */ void r5(r2 r2Var, long j16, yg.o2 o2Var, Map map, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportExtended");
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        ((com.tencent.mm.feature.performance.q) r2Var).sa(j16, o2Var, map, lVar);
    }
}
