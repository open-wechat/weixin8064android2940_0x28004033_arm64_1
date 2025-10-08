package ca1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f21234d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21234d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f21234d;
        this.f21234d = i16 + 1;
        if (i16 == 0) {
            return v1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
