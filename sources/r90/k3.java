package r90;

import java.util.Iterator;
import q90.g5;

/* loaded from: classes5.dex */
public class k3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343491d = 0;

    public k3(l3 l3Var, j3 j3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343491d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343491d;
        this.f343491d = i16 + 1;
        if (i16 == 0) {
            return g5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
