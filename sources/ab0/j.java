package ab0;

import ca4.l0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f2134d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2134d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f2134d;
        this.f2134d = i16 + 1;
        if (i16 == 0) {
            return l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
