package s44;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351859d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351859d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351859d;
        this.f351859d = i16 + 1;
        if (i16 == 0) {
            return b54.c0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
