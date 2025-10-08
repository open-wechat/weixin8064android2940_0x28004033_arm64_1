package jv0;

import da3.n2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f284328d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f284328d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f284328d;
        this.f284328d = i16 + 1;
        if (i16 == 0) {
            return n2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
