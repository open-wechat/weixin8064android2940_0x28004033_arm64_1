package e10;

import java.util.Iterator;
import xr2.d0;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f217673d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f217673d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f217673d;
        this.f217673d = i16 + 1;
        if (i16 == 0) {
            return d0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
