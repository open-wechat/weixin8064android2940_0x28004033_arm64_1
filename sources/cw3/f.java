package cw3;

import java.util.Iterator;
import pq3.q2;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f206591d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f206591d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f206591d;
        this.f206591d = i16 + 1;
        if (i16 == 0) {
            return q2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
