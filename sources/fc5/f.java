package fc5;

import bv4.m;
import dc5.h;
import rh2.g;

/* loaded from: classes9.dex */
public interface f extends m {
    static /* synthetic */ void Be(f fVar, e eVar, float f16, h hVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkPreloadLiveSquare");
        }
        if ((i16 & 2) != 0) {
            f16 = 0.0f;
        }
        if ((i16 & 4) != 0) {
            hVar = null;
        }
        ((g) fVar).aa(eVar, f16, hVar);
    }
}
