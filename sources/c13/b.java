package c13;

import com.tencent.mm.plugin.location.ui.impl.y;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19035d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19035d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19035d;
        this.f19035d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
