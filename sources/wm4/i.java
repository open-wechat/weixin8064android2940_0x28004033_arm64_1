package wm4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f393780d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f393780d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f393780d;
        this.f393780d = i16 + 1;
        if (i16 == 0) {
            return n1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
