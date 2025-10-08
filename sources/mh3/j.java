package mh3;

import java.util.Iterator;
import ml4.o0;
import oh3.m1;

/* loaded from: classes.dex */
public class j implements Iterator {

    /* renamed from: d */
    public int f304996d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f304996d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f304996d;
        this.f304996d = i16 + 1;
        if (i16 == 0) {
            return o0.INSTANCE;
        }
        if (i16 == 1) {
            return m1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
