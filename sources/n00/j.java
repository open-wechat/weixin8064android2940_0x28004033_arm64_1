package n00;

import java.util.Iterator;
import qq2.i0;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f307907d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307907d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307907d;
        this.f307907d = i16 + 1;
        if (i16 == 0) {
            return i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
