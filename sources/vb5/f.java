package vb5;

import com.tencent.mm.feature.finder.live.n5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380884d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380884d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380884d;
        this.f380884d = i16 + 1;
        if (i16 == 0) {
            return n5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
