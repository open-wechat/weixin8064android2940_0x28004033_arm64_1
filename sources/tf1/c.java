package tf1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f364184d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f364184d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f364184d;
        this.f364184d = i16 + 1;
        if (i16 == 0) {
            return sf1.k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
