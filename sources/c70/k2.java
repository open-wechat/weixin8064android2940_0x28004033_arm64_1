package c70;

import fl0.a7;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class k2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19856d = 0;

    public k2(l2 l2Var, j2 j2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19856d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19856d;
        this.f19856d = i16 + 1;
        if (i16 == 0) {
            return a7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
