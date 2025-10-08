package k42;

import java.util.Iterator;

/* loaded from: classes.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f286218d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f286218d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f286218d;
        this.f286218d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
