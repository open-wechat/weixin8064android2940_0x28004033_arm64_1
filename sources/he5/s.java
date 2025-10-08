package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class s extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261048d;

    public s(y yVar, n nVar) {
        this.f261048d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        y yVar = this.f261048d;
        y.a(i16, yVar.f261055a.f261022f.f261013f);
        return yVar.c(yVar.f261055a.f261022f.f261014g + (i16 * 8)).o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261048d.f261055a.f261022f.f261013f;
    }
}
