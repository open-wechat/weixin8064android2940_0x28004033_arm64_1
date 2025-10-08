package vk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class j implements Iterator, ei5.a {

    /* renamed from: d */
    public Object f384138d;

    /* renamed from: e */
    public int f384139e = -2;

    /* renamed from: f */
    public final /* synthetic */ k f384140f;

    public j(k kVar) {
        this.f384140f = kVar;
    }

    public final void b() {
        Object objInvoke;
        int i16 = this.f384139e;
        k kVar = this.f384140f;
        if (i16 == -2) {
            objInvoke = kVar.f384143a.invoke();
        } else {
            di5.l lVar = kVar.f384144b;
            Object obj = this.f384138d;
            kotlin.jvm.internal.o.d(obj);
            objInvoke = lVar.invoke(obj);
        }
        this.f384138d = objInvoke;
        this.f384139e = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f384139e < 0) {
            b();
        }
        return this.f384139e == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f384139e < 0) {
            b();
        }
        if (this.f384139e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f384138d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f384139e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
