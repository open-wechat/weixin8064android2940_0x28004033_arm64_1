package hy2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f265638d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f265638d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f265638d;
        this.f265638d = i16 + 1;
        if (i16 == 0) {
            return z.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
