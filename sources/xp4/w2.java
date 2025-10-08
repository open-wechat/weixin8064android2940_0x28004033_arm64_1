package xp4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f426169d = 0;

    public w2(x2 x2Var, v2 v2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f426169d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f426169d;
        this.f426169d = i16 + 1;
        if (i16 == 0) {
            return o1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
