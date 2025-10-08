package hb0;

import gb0.y0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f260398d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f260398d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f260398d;
        this.f260398d = i16 + 1;
        if (i16 == 0) {
            return y0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
