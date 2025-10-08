package s95;

import java.util.Iterator;
import s85.u1;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f354115d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354115d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354115d;
        this.f354115d = i16 + 1;
        if (i16 == 0) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
