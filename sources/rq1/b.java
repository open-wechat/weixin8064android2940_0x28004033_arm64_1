package rq1;

import com.tencent.mm.plugin.datareport.flutter.g;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f348548d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f348548d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f348548d;
        this.f348548d = i16 + 1;
        if (i16 == 0) {
            return g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
