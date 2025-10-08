package b50;

import java.util.Iterator;

/* loaded from: classes.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f12591d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12591d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f12591d;
        this.f12591d = i16 + 1;
        if (i16 == 0) {
            return g1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
