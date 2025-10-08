package lc0;

import wm4.k4;

/* loaded from: classes13.dex */
public interface y {
    static /* synthetic */ void a(y yVar, int i16, boolean z16, int i17, boolean z17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: faceTrack");
        }
        if ((i18 & 2) != 0) {
            z16 = false;
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        if ((i18 & 8) != 0) {
            z17 = false;
        }
        ((k4) yVar).q(i16, z16, i17, z17);
    }

    static /* synthetic */ void b(y yVar, String str, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeFilter");
        }
        if ((i16 & 2) != 0) {
            f16 = 1.0f;
        }
        ((k4) yVar).g(str, f16);
    }

    static /* synthetic */ int c(y yVar, int i16, int i17, long j16, int i18, boolean z16, boolean z17, boolean z18, int i19, Object obj) {
        if (obj == null) {
            return ((k4) yVar).x(i16, i17, (i19 & 4) != 0 ? 0L : j16, (i19 & 8) != 0 ? 0 : i18, (i19 & 16) != 0 ? false : z16, (i19 & 32) != 0 ? true : z17, (i19 & 64) != 0 ? false : z18);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: render");
    }
}
