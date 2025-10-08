package cq3;

import eq3.j0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f205398d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f205398d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f205398d;
        this.f205398d = i16 + 1;
        if (i16 == 0) {
            return j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
