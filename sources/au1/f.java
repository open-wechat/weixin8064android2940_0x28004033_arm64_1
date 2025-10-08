package au1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f9269d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9269d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f9269d;
        this.f9269d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
