package t74;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362062d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362062d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362062d;
        this.f362062d = i16 + 1;
        if (i16 == 0) {
            return g0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
