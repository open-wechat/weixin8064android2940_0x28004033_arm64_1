package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class v extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261051d;

    public v(y yVar, n nVar) {
        this.f261051d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d */
    public String get(int i16) {
        y yVar = this.f261051d;
        y.a(i16, yVar.f261055a.f261018b.f261013f);
        return yVar.c(yVar.c(yVar.f261055a.f261018b.f261014g + (i16 * 4)).m()).r().f261006e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261051d.f261055a.f261018b.f261013f;
    }
}
