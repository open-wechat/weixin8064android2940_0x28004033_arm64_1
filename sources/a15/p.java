package a15;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f642d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f642d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f642d;
        this.f642d = i16 + 1;
        if (i16 == 0) {
            return b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
