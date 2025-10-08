package v75;

import java.util.Iterator;
import u75.z0;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380092d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380092d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380092d;
        this.f380092d = i16 + 1;
        if (i16 == 0) {
            return z0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
