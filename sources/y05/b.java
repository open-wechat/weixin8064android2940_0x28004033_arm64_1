package y05;

import com.tencent.mm.feature.emoji.pa;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f428628d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428628d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428628d;
        this.f428628d = i16 + 1;
        if (i16 == 0) {
            return pa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
