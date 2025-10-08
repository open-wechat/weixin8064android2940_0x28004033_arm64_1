package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.t3;
import kotlinx.coroutines.v1;

/* loaded from: classes12.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f293147a = new l0("UNDEFINED");

    /* renamed from: b, reason: collision with root package name */
    public static final l0 f293148b = new l0("REUSABLE_CLAIMED");

    /* JADX WARN: Finally extract failed */
    public static final void a(Continuation continuation, Object obj, di5.l lVar) {
        boolean z16;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Object objB = kotlinx.coroutines.h0.b(obj, lVar);
        if (dispatchedContinuation.dispatcher.v(dispatchedContinuation.getContext())) {
            dispatchedContinuation._state = objB;
            dispatchedContinuation.resumeMode = 1;
            dispatchedContinuation.dispatcher.t(dispatchedContinuation.getContext(), dispatchedContinuation);
            return;
        }
        v1 v1VarA = t3.f293325a.a();
        if (v1VarA.C()) {
            dispatchedContinuation._state = objB;
            dispatchedContinuation.resumeMode = 1;
            v1VarA.A(dispatchedContinuation);
            return;
        }
        v1VarA.B(true);
        try {
            th5.l context = dispatchedContinuation.getContext();
            int i16 = q2.K0;
            q2 q2Var = (q2) context.get(p2.f293217d);
            if (q2Var == null || q2Var.a()) {
                z16 = false;
            } else {
                CancellationException cancellationExceptionC = ((b3) q2Var).C();
                dispatchedContinuation.cancelCompletedResult$kotlinx_coroutines_core(objB, cancellationExceptionC);
                Result.Companion companion = Result.INSTANCE;
                dispatchedContinuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cancellationExceptionC)));
                z16 = true;
            }
            if (!z16) {
                Continuation<T> continuation2 = dispatchedContinuation.continuation;
                Object obj2 = dispatchedContinuation.countOrElement;
                th5.l context2 = continuation2.getContext();
                Object objC = r0.c(context2, obj2);
                a4 a4VarC = objC != r0.f293172a ? kotlinx.coroutines.l0.c(continuation2, context2, objC) : null;
                try {
                    dispatchedContinuation.continuation.resumeWith(obj);
                    if (a4VarC == null || a4VarC.k0()) {
                        r0.a(context2, objC);
                    }
                } catch (Throwable th6) {
                    if (a4VarC == null || a4VarC.k0()) {
                        r0.a(context2, objC);
                    }
                    throw th6;
                }
            }
            while (v1VarA.E()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
