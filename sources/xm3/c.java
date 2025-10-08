package xm3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f425331d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f425331d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f425331d;
        this.f425331d = i16 + 1;
        if (i16 == 0) {
            return bo3.r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
