package ol0;

import di5.l;

/* loaded from: classes11.dex */
public interface c {
    static /* synthetic */ boolean a(c cVar, boolean z16, int i16, l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pull");
        }
        if ((i17 & 1) != 0) {
            z16 = false;
        }
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        if ((i17 & 4) != 0) {
            lVar = null;
        }
        return cVar.b(z16, i16, lVar);
    }

    boolean b(boolean z16, int i16, l lVar);
}
