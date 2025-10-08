package pz4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f332012d = 0;

    public t(u uVar, s sVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f332012d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f332012d;
        this.f332012d = i16 + 1;
        if (i16 == 0) {
            return h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
