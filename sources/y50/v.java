package y50;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f430005d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f430005d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f430005d;
        this.f430005d = i16 + 1;
        if (i16 == 0) {
            return x50.l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
