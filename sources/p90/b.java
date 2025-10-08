package p90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f325815d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f325815d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f325815d;
        this.f325815d = i16 + 1;
        if (i16 == 0) {
            return o90.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
