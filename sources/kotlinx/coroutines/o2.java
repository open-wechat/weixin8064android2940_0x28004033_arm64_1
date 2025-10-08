package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* loaded from: classes12.dex */
public abstract class o2 {
    public static /* synthetic */ void a(q2 q2Var, CancellationException cancellationException, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if ((i16 & 1) != 0) {
            cancellationException = null;
        }
        q2Var.b(cancellationException);
    }

    public static /* synthetic */ r1 b(q2 q2Var, boolean z16, boolean z17, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        return ((b3) q2Var).O(z16, z17, lVar);
    }
}
