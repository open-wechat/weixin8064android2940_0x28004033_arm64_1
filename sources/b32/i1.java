package b32;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public interface i1 extends d05.c {
    static /* synthetic */ boolean Y2(i1 i1Var, boolean z16, ru0.c cVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestLocation");
        }
        if ((i16 & 2) != 0) {
            cVar = null;
        }
        return ((to2.c0) i1Var).E3(z16, cVar);
    }

    static /* synthetic */ void f0(i1 i1Var, MMActivity mMActivity, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestLocationPermissionWithAlert");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        ((to2.c0) i1Var).F3(mMActivity, z16);
    }
}
