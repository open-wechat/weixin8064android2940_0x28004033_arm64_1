package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes12.dex */
public abstract class n1 {
    public static final void a(m1 m1Var, Continuation continuation, boolean z16) {
        Object successfulResult$kotlinx_coroutines_core;
        Object objTakeState$kotlinx_coroutines_core = m1Var.takeState$kotlinx_coroutines_core();
        Throwable exceptionalResult$kotlinx_coroutines_core = m1Var.getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            Result.Companion companion = Result.INSTANCE;
            successfulResult$kotlinx_coroutines_core = ResultKt.createFailure(exceptionalResult$kotlinx_coroutines_core);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            successfulResult$kotlinx_coroutines_core = m1Var.getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        }
        Object objM311constructorimpl = Result.m311constructorimpl(successfulResult$kotlinx_coroutines_core);
        if (!z16) {
            continuation.resumeWith(objM311constructorimpl);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation<T> continuation2 = dispatchedContinuation.continuation;
        Object obj = dispatchedContinuation.countOrElement;
        th5.l context = continuation2.getContext();
        Object objC = kotlinx.coroutines.internal.r0.c(context, obj);
        a4 a4VarC = objC != kotlinx.coroutines.internal.r0.f293172a ? l0.c(continuation2, context, objC) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(objM311constructorimpl);
        } finally {
            if (a4VarC == null || a4VarC.k0()) {
                kotlinx.coroutines.internal.r0.a(context, objC);
            }
        }
    }
}
