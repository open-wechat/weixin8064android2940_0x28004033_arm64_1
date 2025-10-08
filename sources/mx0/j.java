package mx0;

import java.util.Iterator;
import ox0.a2;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f307455d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307455d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307455d;
        this.f307455d = i16 + 1;
        if (i16 == 0) {
            return a2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
