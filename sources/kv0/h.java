package kv0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f294214d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f294214d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f294214d;
        this.f294214d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
