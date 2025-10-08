package po3;

import java.util.Iterator;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329266d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329266d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329266d;
        this.f329266d = i16 + 1;
        if (i16 == 0) {
            return k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
