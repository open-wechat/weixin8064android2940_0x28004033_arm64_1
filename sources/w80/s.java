package w80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f389764d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f389764d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f389764d;
        this.f389764d = i16 + 1;
        if (i16 == 0) {
            return v80.x1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
