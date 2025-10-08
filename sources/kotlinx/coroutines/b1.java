package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes11.dex */
public abstract class b1 {
    public static final String a(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String b(Continuation continuation) {
        Object objM311constructorimpl;
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(continuation + '@' + a(continuation));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl) != null) {
            objM311constructorimpl = continuation.getClass().getName() + '@' + a(continuation);
        }
        return (String) objM311constructorimpl;
    }
}
