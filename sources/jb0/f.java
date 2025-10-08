package jb0;

import f12.p2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f279011d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f279011d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f279011d;
        this.f279011d = i16 + 1;
        if (i16 == 0) {
            return p2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
