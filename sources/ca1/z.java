package ca1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f21252d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21252d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f21252d;
        this.f21252d = i16 + 1;
        if (i16 == 0) {
            return y1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
