package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class o extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261016d;

    public o(y yVar, n nVar) {
        this.f261016d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        y yVar = this.f261016d;
        y.a(i16, yVar.f261055a.f261024h.f261013f);
        u uVarC = yVar.c(yVar.f261055a.f261024h.f261014g + (i16 * 4));
        return new e(uVarC.f269619a.position(), uVarC.m());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261016d.f261055a.f261024h.f261013f;
    }
}
