package s40;

import com.tencent.mm.feature.appbrand.support.c2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351728d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351728d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351728d;
        this.f351728d = i16 + 1;
        if (i16 == 0) {
            return c2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
