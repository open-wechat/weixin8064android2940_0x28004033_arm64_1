package l44;

import java.util.Iterator;
import m44.i2;
import m44.l2;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d */
    public int f295757d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f295757d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f295757d;
        this.f295757d = i16 + 1;
        if (i16 == 0) {
            return i2.INSTANCE;
        }
        if (i16 == 1) {
            return l2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
