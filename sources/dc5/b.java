package dc5;

import java.util.Iterator;
import vf2.m;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f210104d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f210104d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f210104d;
        this.f210104d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
