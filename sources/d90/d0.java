package d90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f209153d = 0;

    public d0(e0 e0Var, c0 c0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f209153d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f209153d;
        this.f209153d = i16 + 1;
        if (i16 == 0) {
            return c90.y0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
