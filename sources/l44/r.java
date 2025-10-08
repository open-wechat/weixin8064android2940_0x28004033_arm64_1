package l44;

import java.util.Iterator;
import m44.j1;
import m44.r2;
import m44.u2;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d */
    public int f295763d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f295763d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f295763d;
        this.f295763d = i16 + 1;
        if (i16 == 0) {
            return r2.INSTANCE;
        }
        if (i16 == 1) {
            return u2.INSTANCE;
        }
        if (i16 == 2) {
            return j1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
