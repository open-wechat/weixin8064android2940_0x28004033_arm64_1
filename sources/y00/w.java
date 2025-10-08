package y00;

import dz0.m8;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f428601d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428601d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428601d;
        this.f428601d = i16 + 1;
        if (i16 == 0) {
            return m8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
