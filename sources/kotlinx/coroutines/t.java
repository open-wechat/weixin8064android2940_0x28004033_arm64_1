package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes12.dex */
public abstract class t {
    public static final r a(Continuation continuation) {
        if (!(continuation instanceof DispatchedContinuation)) {
            return new r(continuation, 1);
        }
        r rVarClaimReusableCancellableContinuation = ((DispatchedContinuation) continuation).claimReusableCancellableContinuation();
        if (rVarClaimReusableCancellableContinuation != null) {
            if (!rVarClaimReusableCancellableContinuation.q()) {
                rVarClaimReusableCancellableContinuation = null;
            }
            if (rVarClaimReusableCancellableContinuation != null) {
                return rVarClaimReusableCancellableContinuation;
            }
        }
        return new r(continuation, 2);
    }
}
