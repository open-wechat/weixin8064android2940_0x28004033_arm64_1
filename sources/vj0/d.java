package vj0;

import java.util.Iterator;
import kl0.r0;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383357d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383357d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383357d;
        this.f383357d = i16 + 1;
        if (i16 == 0) {
            return r0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
