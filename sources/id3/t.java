package id3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f269404d = 0;

    public t(u uVar, s sVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f269404d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f269404d;
        this.f269404d = i16 + 1;
        if (i16 == 0) {
            return z0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
