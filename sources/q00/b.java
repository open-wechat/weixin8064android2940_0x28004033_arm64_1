package q00;

import com.tencent.mm.plugin.finder.service.a3;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f332024d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f332024d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f332024d;
        this.f332024d = i16 + 1;
        if (i16 == 0) {
            return a3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
