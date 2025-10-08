package a80;

import java.util.Iterator;
import mh3.a0;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f1537d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1537d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f1537d;
        this.f1537d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
