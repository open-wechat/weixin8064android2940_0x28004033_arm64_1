package ey;

import java.util.Iterator;
import ou.e1;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f224497d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f224497d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f224497d;
        this.f224497d = i16 + 1;
        if (i16 == 0) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
