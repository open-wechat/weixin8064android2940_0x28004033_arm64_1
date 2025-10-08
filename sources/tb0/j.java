package tb0;

import java.util.Iterator;
import sb0.z1;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362968d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362968d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362968d;
        this.f362968d = i16 + 1;
        if (i16 == 0) {
            return z1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
