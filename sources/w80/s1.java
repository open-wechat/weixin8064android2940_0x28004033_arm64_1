package w80;

import java.util.Iterator;
import v80.z2;

/* loaded from: classes5.dex */
public class s1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f389767d = 0;

    public s1(t1 t1Var, r1 r1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f389767d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f389767d;
        this.f389767d = i16 + 1;
        if (i16 == 0) {
            return z2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
