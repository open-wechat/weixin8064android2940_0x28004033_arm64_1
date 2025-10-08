package ph5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes7.dex */
public class e implements Iterator, ei5.a {

    /* renamed from: d */
    public int f327395d;

    /* renamed from: e */
    public final /* synthetic */ h f327396e;

    public e(h hVar) {
        this.f327396e = hVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f327395d < this.f327396e.d();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f327395d;
        this.f327395d = i16 + 1;
        return this.f327396e.get(i16);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
