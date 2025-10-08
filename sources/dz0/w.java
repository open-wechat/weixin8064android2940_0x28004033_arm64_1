package dz0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f217457d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f217457d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f217457d;
        this.f217457d = i16 + 1;
        if (i16 == 0) {
            return q7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
