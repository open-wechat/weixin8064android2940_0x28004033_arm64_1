package nj4;

import java.util.Iterator;
import zb0.e1;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f311878d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f311878d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f311878d;
        this.f311878d = i16 + 1;
        if (i16 == 0) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
