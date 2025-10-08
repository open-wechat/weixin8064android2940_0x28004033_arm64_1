package js2;

import java.util.Iterator;
import po3.k;
import po3.m;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f283899d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f283899d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f283899d;
        this.f283899d = i16 + 1;
        if (i16 == 0) {
            return k.INSTANCE;
        }
        if (i16 == 1) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
