package xt0;

import com.tencent.mm.plugin.appbrand.i9;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f427602d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f427602d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f427602d;
        this.f427602d = i16 + 1;
        if (i16 == 0) {
            return i9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
