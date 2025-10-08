package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343461d = 0;

    public c3(d3 d3Var, b3 b3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343461d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343461d;
        this.f343461d = i16 + 1;
        if (i16 == 0) {
            return sy3.i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
