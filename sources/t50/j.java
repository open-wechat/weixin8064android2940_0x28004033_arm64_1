package t50;

import java.util.Iterator;
import x03.l0;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f361537d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f361537d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f361537d;
        this.f361537d = i16 + 1;
        if (i16 == 0) {
            return l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
