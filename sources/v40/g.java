package v40;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378203d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378203d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378203d;
        this.f378203d = i16 + 1;
        if (i16 == 0) {
            return u40.v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
