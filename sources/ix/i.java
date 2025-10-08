package ix;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f274867d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f274867d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f274867d;
        this.f274867d = i16 + 1;
        if (i16 == 0) {
            return e.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
