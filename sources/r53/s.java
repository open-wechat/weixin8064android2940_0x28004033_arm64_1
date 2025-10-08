package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f342430d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342430d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342430d;
        this.f342430d = i16 + 1;
        if (i16 == 0) {
            return bu0.d1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
