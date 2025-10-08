package qb0;

import java.util.Iterator;
import pb0.n3;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334128d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334128d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334128d;
        this.f334128d = i16 + 1;
        if (i16 == 0) {
            return n3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
