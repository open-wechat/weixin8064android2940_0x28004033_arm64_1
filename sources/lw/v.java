package lw;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f301166d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f301166d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f301166d;
        this.f301166d = i16 + 1;
        if (i16 == 0) {
            return kw.n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
