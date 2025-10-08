package j70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f278062d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f278062d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f278062d;
        this.f278062d = i16 + 1;
        if (i16 == 0) {
            return d80.i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
