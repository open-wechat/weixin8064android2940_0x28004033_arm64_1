package uw3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376461d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376461d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376461d;
        this.f376461d = i16 + 1;
        if (i16 == 0) {
            return j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
