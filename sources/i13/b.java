package i13;

import com.tencent.mm.plugin.luckymoney.model.s2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f266202d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f266202d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f266202d;
        this.f266202d = i16 + 1;
        if (i16 == 0) {
            return s2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
