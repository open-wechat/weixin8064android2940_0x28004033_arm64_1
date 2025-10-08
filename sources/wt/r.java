package wt;

import java.util.Iterator;
import vt.l0;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416972d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416972d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416972d;
        this.f416972d = i16 + 1;
        if (i16 == 0) {
            return l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
