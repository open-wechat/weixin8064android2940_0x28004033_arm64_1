package me0;

import bl4.a0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f304408d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f304408d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f304408d;
        this.f304408d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
