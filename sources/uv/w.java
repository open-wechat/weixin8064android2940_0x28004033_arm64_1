package uv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376184d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376184d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376184d;
        this.f376184d = i16 + 1;
        if (i16 == 0) {
            return tv.d0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
