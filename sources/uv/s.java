package uv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376181d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376181d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376181d;
        this.f376181d = i16 + 1;
        if (i16 == 0) {
            return ep4.m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
