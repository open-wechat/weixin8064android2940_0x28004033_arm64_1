package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class r extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261047d;

    public r(y yVar, n nVar) {
        this.f261047d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        y yVar = this.f261047d;
        y.a(i16, yVar.f261055a.f261025i.f261013f);
        return yVar.c(yVar.f261055a.f261025i.f261014g + (i16 * 8)).n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261047d.f261055a.f261025i.f261013f;
    }
}
