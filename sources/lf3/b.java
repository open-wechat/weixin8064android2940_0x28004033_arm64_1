package lf3;

import com.tencent.mm.feature.performance.s4;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f298053d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f298053d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f298053d;
        this.f298053d = i16 + 1;
        if (i16 == 0) {
            return s4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
