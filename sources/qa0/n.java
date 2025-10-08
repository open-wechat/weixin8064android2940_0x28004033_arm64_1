package qa0;

import java.util.Iterator;
import xp4.g4;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334039d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334039d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334039d;
        this.f334039d = i16 + 1;
        if (i16 == 0) {
            return g4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
