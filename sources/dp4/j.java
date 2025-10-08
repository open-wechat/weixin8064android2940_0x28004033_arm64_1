package dp4;

import gb0.d1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f215303d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f215303d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f215303d;
        this.f215303d = i16 + 1;
        if (i16 == 0) {
            return d1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
