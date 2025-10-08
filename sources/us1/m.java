package us1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class m implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f375372d = 0;

    public m(n nVar, l lVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f375372d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f375372d;
        this.f375372d = i16 + 1;
        if (i16 == 0) {
            return b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
