package nl;

import com.tencent.mm.pluginsdk.model.app.b1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f312606d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f312606d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f312606d;
        this.f312606d = i16 + 1;
        if (i16 == 0) {
            return b1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
