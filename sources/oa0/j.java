package oa0;

import java.util.Iterator;
import na0.b0;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317491d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317491d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317491d;
        this.f317491d = i16 + 1;
        if (i16 == 0) {
            return b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
