package b10;

import h90.k1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f10888d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f10888d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f10888d;
        this.f10888d = i16 + 1;
        if (i16 == 0) {
            return k1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
