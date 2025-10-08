package vb5;

import com.tencent.mm.feature.finder.live.c5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380881d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380881d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380881d;
        this.f380881d = i16 + 1;
        if (i16 == 0) {
            return c5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
