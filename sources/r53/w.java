package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f342441d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342441d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342441d;
        this.f342441d = i16 + 1;
        if (i16 == 0) {
            return dx2.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
