package sj1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f356785d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f356785d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f356785d;
        this.f356785d = i16 + 1;
        if (i16 == 0) {
            return gu.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
