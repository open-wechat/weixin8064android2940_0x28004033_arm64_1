package lw;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f301128d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f301128d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f301128d;
        this.f301128d = i16 + 1;
        if (i16 == 0) {
            return kw.p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
