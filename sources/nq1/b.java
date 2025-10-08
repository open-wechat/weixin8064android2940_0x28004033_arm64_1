package nq1;

import java.util.Iterator;
import uq1.m;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f313332d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f313332d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f313332d;
        this.f313332d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
