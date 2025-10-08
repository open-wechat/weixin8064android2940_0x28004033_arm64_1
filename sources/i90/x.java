package i90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f268545d = 0;

    public x(y yVar, w wVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f268545d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f268545d;
        this.f268545d = i16 + 1;
        if (i16 == 0) {
            return h90.a1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
