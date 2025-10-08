package uz2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f377111d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f377111d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f377111d;
        this.f377111d = i16 + 1;
        if (i16 == 0) {
            return s0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
