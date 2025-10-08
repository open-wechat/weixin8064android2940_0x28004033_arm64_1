package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333852d = 0;

    public w2(x2 x2Var, v2 v2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333852d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333852d;
        this.f333852d = i16 + 1;
        if (i16 == 0) {
            return w4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
