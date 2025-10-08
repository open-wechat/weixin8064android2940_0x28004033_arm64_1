package ph5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes6.dex */
public abstract class c implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f327393d;

    /* renamed from: e, reason: collision with root package name */
    public Object f327394e;

    public abstract void b();

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i16 = this.f327393d;
        if (i16 == 0) {
            this.f327393d = 3;
            b();
            if (this.f327393d != 1) {
                return false;
            }
        } else if (i16 != 1) {
            if (i16 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f327393d;
        if (i16 == 1) {
            this.f327393d = 0;
            return this.f327394e;
        }
        if (i16 != 2) {
            this.f327393d = 3;
            b();
            if (this.f327393d == 1) {
                this.f327393d = 0;
                return this.f327394e;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
