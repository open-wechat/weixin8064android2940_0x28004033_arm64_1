package f82;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f227223d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f227223d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f227223d;
        this.f227223d = i16 + 1;
        if (i16 == 0) {
            return o0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
