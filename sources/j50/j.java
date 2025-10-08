package j50;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f276876d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f276876d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f276876d;
        this.f276876d = i16 + 1;
        if (i16 == 0) {
            return i50.t.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
