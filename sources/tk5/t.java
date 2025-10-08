package tk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class t implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Object f365344d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f365345e = true;

    public t(Object obj) {
        this.f365344d = obj;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f365345e;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f365345e) {
            throw new NoSuchElementException();
        }
        this.f365345e = false;
        return this.f365344d;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
