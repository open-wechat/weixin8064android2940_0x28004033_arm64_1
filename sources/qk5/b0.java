package qk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public final class b0 implements Iterator, ei5.a {

    /* renamed from: d */
    public boolean f337784d = true;

    /* renamed from: e */
    public final /* synthetic */ c0 f337785e;

    public b0(c0 c0Var) {
        this.f337785e = c0Var;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f337784d;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f337784d) {
            throw new NoSuchElementException();
        }
        this.f337784d = false;
        return this.f337785e.f337786d;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
