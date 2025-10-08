package oq;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f321359d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f321359d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f321359d;
        this.f321359d = i16 + 1;
        if (i16 == 0) {
            return sh4.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
