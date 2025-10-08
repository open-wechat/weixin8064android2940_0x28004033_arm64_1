package q20;

import java.util.Iterator;
import p20.v;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f332529d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f332529d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f332529d;
        this.f332529d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
