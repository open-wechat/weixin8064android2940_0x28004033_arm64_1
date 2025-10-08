package dr;

import cr.e1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f215656d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f215656d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f215656d;
        this.f215656d = i16 + 1;
        if (i16 == 0) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
