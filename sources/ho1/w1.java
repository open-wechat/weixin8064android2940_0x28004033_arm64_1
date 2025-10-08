package ho1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f263753d = 0;

    public w1(x1 x1Var, v1 v1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f263753d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f263753d;
        this.f263753d = i16 + 1;
        if (i16 == 0) {
            return n2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
