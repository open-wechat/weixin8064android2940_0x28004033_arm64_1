package qd1;

import com.tencent.mm.plugin.appbrand.app.l1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f335542d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f335542d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f335542d;
        this.f335542d = i16 + 1;
        if (i16 == 0) {
            return l1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
