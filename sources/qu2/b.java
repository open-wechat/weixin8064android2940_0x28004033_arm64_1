package qu2;

import com.tencent.mm.plugin.game.commlib.n;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f340238d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f340238d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f340238d;
        this.f340238d = i16 + 1;
        if (i16 == 0) {
            return n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
