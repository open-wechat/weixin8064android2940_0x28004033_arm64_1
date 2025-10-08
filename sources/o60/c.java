package o60;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f316786d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f316786d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f316786d;
        this.f316786d = i16 + 1;
        if (i16 == 0) {
            return n60.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
