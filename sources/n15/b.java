package n15;

import com.tencent.mm.ui.r8;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f308230d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f308230d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f308230d;
        this.f308230d = i16 + 1;
        if (i16 == 0) {
            return r8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
