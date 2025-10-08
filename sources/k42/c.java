package k42;

import java.util.Iterator;

/* loaded from: classes.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f286185d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f286185d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f286185d;
        this.f286185d = i16 + 1;
        if (i16 == 0) {
            return s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
