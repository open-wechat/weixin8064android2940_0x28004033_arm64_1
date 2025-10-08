package sg0;

import java.util.Iterator;
import nt0.z1;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f355782d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f355782d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f355782d;
        this.f355782d = i16 + 1;
        if (i16 == 0) {
            return z1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
