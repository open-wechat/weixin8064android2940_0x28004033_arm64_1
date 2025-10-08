package bv2;

import com.tencent.mm.plugin.game.luggage.g0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f18237d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18237d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f18237d;
        this.f18237d = i16 + 1;
        if (i16 == 0) {
            return g0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
