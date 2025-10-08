package sh0;

import java.util.Iterator;
import v52.i5;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f356095d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f356095d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f356095d;
        this.f356095d = i16 + 1;
        if (i16 == 0) {
            return i5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
