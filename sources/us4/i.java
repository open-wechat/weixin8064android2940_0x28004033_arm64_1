package us4;

import kotlinx.coroutines.q2;
import kotlinx.coroutines.z0;

/* loaded from: classes.dex */
public interface i {
    static /* synthetic */ q2 c(i iVar, z0 z0Var, di5.p pVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchMain");
        }
        if ((i16 & 1) != 0) {
            z0Var = z0.DEFAULT;
        }
        return iVar.a(z0Var, pVar);
    }

    static /* synthetic */ q2 d(i iVar, z0 z0Var, di5.p pVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchDefault");
        }
        if ((i16 & 1) != 0) {
            z0Var = z0.DEFAULT;
        }
        return iVar.b(z0Var, pVar);
    }

    q2 a(z0 z0Var, di5.p pVar);

    q2 b(z0 z0Var, di5.p pVar);
}
