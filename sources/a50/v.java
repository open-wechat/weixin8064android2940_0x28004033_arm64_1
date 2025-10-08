package a50;

import java.util.Iterator;

/* loaded from: classes.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f1187d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1187d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f1187d;
        this.f1187d = i16 + 1;
        if (i16 == 0) {
            return p1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
