package wb3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f390349d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f390349d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f390349d;
        this.f390349d = i16 + 1;
        if (i16 == 0) {
            return c0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
