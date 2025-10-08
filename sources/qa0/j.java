package qa0;

import java.util.Iterator;
import pa0.g2;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334036d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334036d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334036d;
        this.f334036d = i16 + 1;
        if (i16 == 0) {
            return g2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
