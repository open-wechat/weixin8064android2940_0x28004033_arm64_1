package wt;

import java.util.Iterator;
import vt.q0;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416975d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416975d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416975d;
        this.f416975d = i16 + 1;
        if (i16 == 0) {
            return q0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
