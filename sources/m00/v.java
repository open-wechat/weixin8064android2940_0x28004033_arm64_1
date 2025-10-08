package m00;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f301617d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f301617d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f301617d;
        this.f301617d = i16 + 1;
        if (i16 == 0) {
            return mo2.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
