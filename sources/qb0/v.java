package qb0;

import java.util.Iterator;
import pb0.u3;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334134d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334134d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334134d;
        this.f334134d = i16 + 1;
        if (i16 == 0) {
            return u3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
