package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329509d = 0;

    public m1(n1 n1Var, l1 l1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329509d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329509d;
        this.f329509d = i16 + 1;
        if (i16 == 0) {
            return f12.b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
