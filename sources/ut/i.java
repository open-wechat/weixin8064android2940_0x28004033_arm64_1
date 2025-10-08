package ut;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f375487d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f375487d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f375487d;
        this.f375487d = i16 + 1;
        if (i16 == 0) {
            return j1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
