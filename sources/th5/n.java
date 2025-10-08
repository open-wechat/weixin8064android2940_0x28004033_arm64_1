package th5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class n implements Continuation, vh5.e {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f364639e = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "result");

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f364640d;
    private volatile Object result;

    public n(Continuation delegate, Object obj) {
        o.g(delegate, "delegate");
        this.f364640d = delegate;
        this.result = obj;
    }

    public final Object a() {
        boolean z16;
        Object obj = this.result;
        uh5.a aVar = uh5.a.f373050e;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f364639e;
            uh5.a aVar2 = uh5.a.f373049d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                return uh5.a.f373049d;
            }
            obj = this.result;
        }
        if (obj == uh5.a.f373051f) {
            return uh5.a.f373049d;
        }
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
        return obj;
    }

    @Override // vh5.e
    public vh5.e getCallerFrame() {
        Continuation continuation = this.f364640d;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public l getContext() {
        return this.f364640d.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            uh5.a aVar = uh5.a.f373050e;
            boolean z16 = false;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f364639e;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                        z16 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != aVar) {
                        break;
                    }
                }
                if (z16) {
                    return;
                }
            } else {
                uh5.a aVar2 = uh5.a.f373049d;
                if (obj2 != aVar2) {
                    throw new IllegalStateException("Already resumed");
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f364639e;
                uh5.a aVar3 = uh5.a.f373051f;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                        z16 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != aVar2) {
                        break;
                    }
                }
                if (z16) {
                    this.f364640d.resumeWith(obj);
                    return;
                }
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.f364640d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(Continuation delegate) {
        this(delegate, uh5.a.f373050e);
        o.g(delegate, "delegate");
    }
}
