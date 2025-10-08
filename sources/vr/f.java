package vr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f385542d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f385542d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f385542d;
        this.f385542d = i16 + 1;
        if (i16 == 0) {
            return a15.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
