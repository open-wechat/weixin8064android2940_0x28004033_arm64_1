package hb0;

import gb0.j1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f260395d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f260395d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f260395d;
        this.f260395d = i16 + 1;
        if (i16 == 0) {
            return j1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
