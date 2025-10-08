package iw1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f274782d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f274782d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f274782d;
        this.f274782d = i16 + 1;
        if (i16 == 0) {
            return oy1.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
