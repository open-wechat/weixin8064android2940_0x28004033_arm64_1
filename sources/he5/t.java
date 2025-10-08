package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class t extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261049d;

    public t(y yVar, n nVar) {
        this.f261049d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        y yVar = this.f261049d;
        y.a(i16, yVar.f261055a.f261020d.f261013f);
        return yVar.c(yVar.f261055a.f261020d.f261014g + (i16 * 12)).q();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261049d.f261055a.f261020d.f261013f;
    }
}
