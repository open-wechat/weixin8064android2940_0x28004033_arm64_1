package d80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f208933d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f208933d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f208933d;
        this.f208933d = i16 + 1;
        if (i16 == 0) {
            return i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
