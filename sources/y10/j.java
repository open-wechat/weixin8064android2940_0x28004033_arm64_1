package y10;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f428712d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428712d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428712d;
        this.f428712d = i16 + 1;
        if (i16 == 0) {
            return x10.b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
