package vk5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m extends n implements Iterator, Continuation, ei5.a {

    /* renamed from: d */
    public int f384145d;

    /* renamed from: e */
    public Object f384146e;

    /* renamed from: f */
    public Iterator f384147f;

    /* renamed from: g */
    public Continuation f384148g;

    @Override // vk5.n
    public Object b(Object obj, Continuation frame) {
        this.f384146e = obj;
        this.f384145d = 3;
        this.f384148g = frame;
        uh5.a aVar = uh5.a.f373049d;
        kotlin.jvm.internal.o.g(frame, "frame");
        return aVar;
    }

    public final Throwable c() {
        int i16 = this.f384145d;
        if (i16 == 4) {
            return new NoSuchElementException();
        }
        if (i16 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f384145d);
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i16 = this.f384145d;
            if (i16 != 0) {
                if (i16 != 1) {
                    if (i16 == 2 || i16 == 3) {
                        return true;
                    }
                    if (i16 == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator it = this.f384147f;
                kotlin.jvm.internal.o.d(it);
                if (it.hasNext()) {
                    this.f384145d = 2;
                    return true;
                }
                this.f384147f = null;
            }
            this.f384145d = 5;
            Continuation continuation = this.f384148g;
            kotlin.jvm.internal.o.d(continuation);
            this.f384148g = null;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i16 = this.f384145d;
        if (i16 == 0 || i16 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i16 == 2) {
            this.f384145d = 1;
            Iterator it = this.f384147f;
            kotlin.jvm.internal.o.d(it);
            return it.next();
        }
        if (i16 != 3) {
            throw c();
        }
        this.f384145d = 0;
        Object obj = this.f384146e;
        this.f384146e = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        ResultKt.throwOnFailure(obj);
        this.f384145d = 4;
    }
}
