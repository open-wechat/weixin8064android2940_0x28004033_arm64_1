package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class j1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358682d = 0;

    public j1(k1 k1Var, i1 i1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358682d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358682d;
        this.f358682d = i16 + 1;
        if (i16 == 0) {
            return i3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
