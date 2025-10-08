package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.t3;
import kotlinx.coroutines.v1;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010:\u001a\u000209\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u00a2\u0006\u0004\bK\u0010LJ\u0017\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0016\u00a2\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0016\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0010\u00a2\u0006\u0004\b\u001d\u0010\u001eJ \u0010\"\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\b\"\u0010#J9\u0010&\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0016\b\b\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010$H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b&\u0010'J!\u0010+\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u0016H\u0010\u00a2\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u001cH\u0086\b\u00a2\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b/\u0010#J\u001f\u00105\u001a\u00020\r2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\b3\u00104J\u000f\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010<R\u001e\u0010=\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e\u00a2\u0006\f\n\u0004\b=\u0010>\u0012\u0004\b?\u0010\u000fR\u0014\u0010@\u001a\u00020\u001c8\u0000X\u0081\u0004\u00a2\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bA\u0010\u0013R\u0014\u00101\u001a\u0002008\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\bC\u0010DR\u001c\u0010G\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004\u00a2\u0006\u0006\u001a\u0004\bH\u0010I\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006M"}, d2 = {"Lkotlinx/coroutines/internal/DispatchedContinuation;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/m1;", "Lvh5/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "isReusable", "()Z", "Loh5/f0;", "awaitReusability", "()V", "release", "Lkotlinx/coroutines/r;", "claimReusableCancellableContinuation", "()Lkotlinx/coroutines/r;", "Lkotlinx/coroutines/q;", "continuation", "", "tryReleaseClaimedContinuation", "(Lkotlinx/coroutines/q;)Ljava/lang/Throwable;", "cause", "postponeCancellation", "(Ljava/lang/Throwable;)Z", "", "takeState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "takeState", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "onCancellation", "resumeCancellableWith", "(Ljava/lang/Object;Ldi5/l;)V", "takenState", "cancelCompletedResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelCompletedResult", "state", "resumeCancelled", "(Ljava/lang/Object;)Z", "resumeUndispatchedWith", "Lth5/l;", "context", "value", "dispatchYield$kotlinx_coroutines_core", "(Lth5/l;Ljava/lang/Object;)V", "dispatchYield", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/o0;", "dispatcher", "Lkotlinx/coroutines/o0;", "Lkotlin/coroutines/Continuation;", "_state", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "countOrElement", "getReusableCancellableContinuation", "reusableCancellableContinuation", "getContext", "()Lth5/l;", "getCallerFrame", "()Lvh5/e;", "callerFrame", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "delegate", "<init>", "(Lkotlinx/coroutines/o0;Lkotlin/coroutines/Continuation;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes12.dex */
public final class DispatchedContinuation<T> extends m1 implements vh5.e, Continuation<T> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _reusableCancellableContinuation$FU = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation");

    /* renamed from: d */
    public static final /* synthetic */ int f293128d = 0;
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public Object _state;
    public final Continuation<T> continuation;
    public final Object countOrElement;
    public final kotlinx.coroutines.o0 dispatcher;

    /* JADX WARN: Multi-variable type inference failed */
    public DispatchedContinuation(kotlinx.coroutines.o0 o0Var, Continuation<? super T> continuation) {
        super(-1);
        this.dispatcher = o0Var;
        this.continuation = continuation;
        this._state = i.f293147a;
        this.countOrElement = r0.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    private final kotlinx.coroutines.r getReusableCancellableContinuation() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof kotlinx.coroutines.r) {
            return (kotlinx.coroutines.r) obj;
        }
        return null;
    }

    public static /* synthetic */ void get_state$kotlinx_coroutines_core$annotations() {
    }

    public final void awaitReusability() {
        while (this._reusableCancellableContinuation == i.f293148b) {
        }
    }

    @Override // kotlinx.coroutines.m1
    public void cancelCompletedResult$kotlinx_coroutines_core(Object takenState, Throwable cause) {
        if (takenState instanceof kotlinx.coroutines.e0) {
            ((kotlinx.coroutines.e0) takenState).f292828b.invoke(cause);
        }
    }

    public final kotlinx.coroutines.r claimReusableCancellableContinuation() {
        boolean z16;
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            l0 l0Var = i.f293148b;
            if (obj == null) {
                this._reusableCancellableContinuation = l0Var;
                return null;
            }
            if (obj instanceof kotlinx.coroutines.r) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, l0Var)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    return (kotlinx.coroutines.r) obj;
                }
            } else if (obj != l0Var && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void dispatchYield$kotlinx_coroutines_core(th5.l context, T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.u(context, this);
    }

    @Override // vh5.e
    public vh5.e getCallerFrame() {
        Continuation<T> continuation = this.continuation;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return this.continuation.getContext();
    }

    @Override // kotlinx.coroutines.m1
    public Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this;
    }

    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final boolean isReusable() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean postponeCancellation(Throwable cause) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            l0 l0Var = i.f293148b;
            boolean z16 = false;
            boolean z17 = true;
            if (kotlin.jvm.internal.o.b(obj, l0Var)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, l0Var, cause)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != l0Var) {
                        break;
                    }
                }
                if (z16) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _reusableCancellableContinuation$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, null)) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        z17 = false;
                        break;
                    }
                }
                if (z17) {
                    return false;
                }
            }
        }
    }

    public final void release() {
        awaitReusability();
        kotlinx.coroutines.r reusableCancellableContinuation = getReusableCancellableContinuation();
        if (reusableCancellableContinuation != null) {
            reusableCancellableContinuation.e();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void resumeCancellableWith(Object result, di5.l onCancellation) {
        boolean z16;
        Object objB = kotlinx.coroutines.h0.b(result, onCancellation);
        if (this.dispatcher.v(getContext())) {
            this._state = objB;
            this.resumeMode = 1;
            this.dispatcher.t(getContext(), this);
            return;
        }
        v1 v1VarA = t3.f293325a.a();
        if (v1VarA.C()) {
            this._state = objB;
            this.resumeMode = 1;
            v1VarA.A(this);
            return;
        }
        v1VarA.B(true);
        try {
            th5.l context = getContext();
            int i16 = q2.K0;
            q2 q2Var = (q2) context.get(p2.f293217d);
            if (q2Var == null || q2Var.a()) {
                z16 = false;
            } else {
                CancellationException cancellationExceptionC = ((b3) q2Var).C();
                cancelCompletedResult$kotlinx_coroutines_core(objB, cancellationExceptionC);
                Result.Companion companion = Result.INSTANCE;
                resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cancellationExceptionC)));
                z16 = true;
            }
            if (!z16) {
                Continuation<T> continuation = this.continuation;
                Object obj = this.countOrElement;
                th5.l context2 = continuation.getContext();
                Object objC = r0.c(context2, obj);
                a4 a4VarC = objC != r0.f293172a ? kotlinx.coroutines.l0.c(continuation, context2, objC) : null;
                try {
                    this.continuation.resumeWith(result);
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

    public final boolean resumeCancelled(Object state) {
        th5.l context = getContext();
        int i16 = q2.K0;
        q2 q2Var = (q2) context.get(p2.f293217d);
        if (q2Var == null || q2Var.a()) {
            return false;
        }
        CancellationException cancellationExceptionC = ((b3) q2Var).C();
        cancelCompletedResult$kotlinx_coroutines_core(state, cancellationExceptionC);
        Result.Companion companion = Result.INSTANCE;
        resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cancellationExceptionC)));
        return true;
    }

    public final void resumeUndispatchedWith(Object result) {
        Continuation<T> continuation = this.continuation;
        Object obj = this.countOrElement;
        th5.l context = continuation.getContext();
        Object objC = r0.c(context, obj);
        a4 a4VarC = objC != r0.f293172a ? kotlinx.coroutines.l0.c(continuation, context, objC) : null;
        try {
            this.continuation.resumeWith(result);
        } finally {
            if (a4VarC == null || a4VarC.k0()) {
                r0.a(context, objC);
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        th5.l context = this.continuation.getContext();
        Object objB = kotlinx.coroutines.h0.b(result, null);
        if (this.dispatcher.v(context)) {
            this._state = objB;
            this.resumeMode = 0;
            this.dispatcher.t(context, this);
            return;
        }
        v1 v1VarA = t3.f293325a.a();
        if (v1VarA.C()) {
            this._state = objB;
            this.resumeMode = 0;
            v1VarA.A(this);
            return;
        }
        v1VarA.B(true);
        try {
            th5.l context2 = getContext();
            Object objC = r0.c(context2, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                while (v1VarA.E()) {
                }
            } finally {
                r0.a(context2, objC);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // kotlinx.coroutines.m1
    public Object takeState$kotlinx_coroutines_core() {
        Object obj = this._state;
        this._state = i.f293147a;
        return obj;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + b1.b(this.continuation) + ']';
    }

    public final Throwable tryReleaseClaimedContinuation(kotlinx.coroutines.q continuation) {
        boolean z16;
        do {
            Object obj = this._reusableCancellableContinuation;
            l0 l0Var = i.f293148b;
            z16 = false;
            if (obj != l0Var) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (z16) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _reusableCancellableContinuation$FU;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, l0Var, continuation)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(this) != l0Var) {
                    break;
                }
            }
        } while (!z16);
        return null;
    }
}
