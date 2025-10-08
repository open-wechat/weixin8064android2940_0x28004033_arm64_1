package h94;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f260184d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f260184d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f260184d;
        this.f260184d = i16 + 1;
        if (i16 == 0) {
            return wa0.e0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
