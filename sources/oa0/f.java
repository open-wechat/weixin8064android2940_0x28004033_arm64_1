package oa0;

import java.util.Iterator;
import na0.u;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317488d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317488d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317488d;
        this.f317488d = i16 + 1;
        if (i16 == 0) {
            return u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
