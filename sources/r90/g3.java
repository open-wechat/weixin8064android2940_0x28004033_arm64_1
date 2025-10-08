package r90;

import java.util.Iterator;
import q90.e5;

/* loaded from: classes5.dex */
public class g3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343476d = 0;

    public g3(h3 h3Var, f3 f3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343476d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343476d;
        this.f343476d = i16 + 1;
        if (i16 == 0) {
            return e5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
