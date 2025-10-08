package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f329620d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329620d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329620d;
        this.f329620d = i16 + 1;
        if (i16 == 0) {
            return q42.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
