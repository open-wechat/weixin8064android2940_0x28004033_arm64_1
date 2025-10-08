package k80;

import java.util.Iterator;
import oc4.c0;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f287107d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f287107d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f287107d;
        this.f287107d = i16 + 1;
        if (i16 == 0) {
            return c0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
