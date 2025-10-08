package ss4;

import java.util.Iterator;
import mo3.j;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358798d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358798d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358798d;
        this.f358798d = i16 + 1;
        if (i16 == 0) {
            return j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
