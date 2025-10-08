package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387442d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387442d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387442d;
        this.f387442d = i16 + 1;
        if (i16 == 0) {
            return b12.k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
