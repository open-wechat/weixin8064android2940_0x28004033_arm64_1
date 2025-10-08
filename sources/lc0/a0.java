package lc0;

import java.util.Map;

/* loaded from: classes13.dex */
public interface a0 extends bv4.m {
    static /* synthetic */ y O4(a0 a0Var, int i16, u uVar, Map map, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newXLabEffect");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            uVar = u.f297410e;
        }
        if ((i17 & 4) != 0) {
            map = null;
        }
        if ((i17 & 8) != 0) {
            z16 = false;
        }
        return ((kc0.k) a0Var).aa(i16, uVar, map, z16);
    }
}
