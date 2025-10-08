package o50;

import j73.g;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f316529d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f316529d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f316529d;
        this.f316529d = i16 + 1;
        if (i16 == 0) {
            return g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
