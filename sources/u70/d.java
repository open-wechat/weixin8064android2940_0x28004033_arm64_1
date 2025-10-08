package u70;

import java.util.Iterator;

/* loaded from: classes.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f370450d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f370450d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f370450d;
        this.f370450d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
