package ol1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f320435d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f320435d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f320435d;
        this.f320435d = i16 + 1;
        if (i16 == 0) {
            return nl1.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
