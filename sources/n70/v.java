package n70;

import java.util.Iterator;
import m70.g0;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f309193d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f309193d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f309193d;
        this.f309193d = i16 + 1;
        if (i16 == 0) {
            return g0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
