package mx0;

import java.util.Iterator;
import ox0.v1;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f307438d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307438d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307438d;
        this.f307438d = i16 + 1;
        if (i16 == 0) {
            return v1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
