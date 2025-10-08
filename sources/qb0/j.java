package qb0;

import java.util.Iterator;
import pb0.f3;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334125d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334125d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334125d;
        this.f334125d = i16 + 1;
        if (i16 == 0) {
            return f3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
