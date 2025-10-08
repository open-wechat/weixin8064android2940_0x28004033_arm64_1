package m00;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f301594d = 0;

    public d0(e0 e0Var, c0 c0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f301594d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f301594d;
        this.f301594d = i16 + 1;
        if (i16 == 0) {
            return mo2.l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
