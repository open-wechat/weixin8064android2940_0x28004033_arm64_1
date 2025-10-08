package sg;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f355776d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f355776d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f355776d;
        this.f355776d = i16 + 1;
        if (i16 == 0) {
            return gl0.o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
