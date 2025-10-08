package v11;

import java.util.Iterator;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f377797d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f377797d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f377797d;
        this.f377797d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
