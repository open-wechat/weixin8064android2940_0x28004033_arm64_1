package f12;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f225628d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f225628d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f225628d;
        this.f225628d = i16 + 1;
        if (i16 == 0) {
            return b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
