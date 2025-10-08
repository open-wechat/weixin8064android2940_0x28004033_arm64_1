package v40;

import java.util.Iterator;
import u40.p0;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378212d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378212d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378212d;
        this.f378212d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
