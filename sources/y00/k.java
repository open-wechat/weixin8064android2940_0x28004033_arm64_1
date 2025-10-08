package y00;

import com.tencent.mm.feature.finder.live.j5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f428588d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428588d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428588d;
        this.f428588d = i16 + 1;
        if (i16 == 0) {
            return j5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
