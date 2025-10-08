package lb0;

import java.util.Iterator;
import wm4.m2;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f297075d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f297075d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f297075d;
        this.f297075d = i16 + 1;
        if (i16 == 0) {
            return m2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
