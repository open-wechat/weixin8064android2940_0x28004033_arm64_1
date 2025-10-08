package vh5;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.o0;

/* loaded from: classes12.dex */
public abstract class d extends a {
    private final th5.l _context;
    private transient Continuation<Object> intercepted;

    public d(Continuation continuation, th5.l lVar) {
        super(continuation);
        this._context = lVar;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        th5.l lVar = this._context;
        o.d(lVar);
        return lVar;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> dispatchedContinuation = this.intercepted;
        if (dispatchedContinuation == null) {
            th5.l context = getContext();
            int i16 = th5.f.Y0;
            th5.f fVar = (th5.f) context.get(th5.e.f364636d);
            dispatchedContinuation = fVar != null ? new DispatchedContinuation((o0) fVar, this) : this;
            this.intercepted = dispatchedContinuation;
        }
        return dispatchedContinuation;
    }

    @Override // vh5.a
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            th5.l context = getContext();
            int i16 = th5.f.Y0;
            th5.i iVar = context.get(th5.e.f364636d);
            o.d(iVar);
            ((DispatchedContinuation) continuation).release();
        }
        this.intercepted = c.f381883d;
    }

    public d(Continuation continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }
}
