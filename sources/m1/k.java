package m1;

import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class k extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Object f301920f;

    public k(Object obj, int i16) {
        super(i16, 1);
        this.f301920f = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f301896d++;
        return this.f301920f;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f301896d--;
        return this.f301920f;
    }
}
