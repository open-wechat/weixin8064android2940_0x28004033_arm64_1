package al5;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.u2;

/* loaded from: classes12.dex */
public final class m0 extends vh5.d implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final kotlinx.coroutines.flow.k f4227d;

    /* renamed from: e */
    public final th5.l f4228e;

    /* renamed from: f */
    public final int f4229f;

    /* renamed from: g */
    public th5.l f4230g;

    /* renamed from: h */
    public Continuation f4231h;

    public m0(kotlinx.coroutines.flow.k kVar, th5.l lVar) {
        super(i0.f4207d, th5.m.f364638d);
        this.f4227d = kVar;
        this.f4228e = lVar;
        this.f4229f = ((Number) lVar.fold(0, l0.f4223d)).intValue();
    }

    public final Object a(Continuation continuation, Object obj) {
        th5.l context = continuation.getContext();
        u2.g(context);
        th5.l lVar = this.f4230g;
        if (lVar != context) {
            if (lVar instanceof c0) {
                throw new IllegalStateException(wk5.b0.b("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((c0) lVar).f4186d + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new p0(this))).intValue() != this.f4229f) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f4228e + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f4230g = context;
        }
        this.f4231h = continuation;
        Object objInvoke = o0.f4234a.invoke(this.f4227d, obj, this);
        if (!kotlin.jvm.internal.o.b(objInvoke, uh5.a.f373049d)) {
            this.f4231h = null;
        }
        return objInvoke;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        try {
            Object objA = a(continuation, obj);
            return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
        } catch (Throwable th6) {
            this.f4230g = new c0(th6, continuation.getContext());
            throw th6;
        }
    }

    @Override // vh5.a, vh5.e
    public vh5.e getCallerFrame() {
        Continuation continuation = this.f4231h;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // vh5.d, kotlin.coroutines.Continuation
    public th5.l getContext() {
        th5.l lVar = this.f4230g;
        return lVar == null ? th5.m.f364638d : lVar;
    }

    @Override // vh5.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // vh5.a
    public Object invokeSuspend(Object obj) {
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        if (thM314exceptionOrNullimpl != null) {
            this.f4230g = new c0(thM314exceptionOrNullimpl, getContext());
        }
        Continuation continuation = this.f4231h;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return uh5.a.f373049d;
    }

    @Override // vh5.d, vh5.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
