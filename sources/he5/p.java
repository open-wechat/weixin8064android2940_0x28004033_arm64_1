package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class p extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261043d;

    public p(y yVar, n nVar) {
        this.f261043d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        y yVar = this.f261043d;
        y.a(i16, yVar.f261055a.f261023g.f261013f);
        return yVar.c(yVar.f261055a.f261023g.f261014g + (i16 * 32)).h();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261043d.f261055a.f261023g.f261013f;
    }
}
