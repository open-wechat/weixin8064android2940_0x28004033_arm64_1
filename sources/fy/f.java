package fy;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f234010d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f234010d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f234010d;
        this.f234010d = i16 + 1;
        if (i16 == 0) {
            return s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
