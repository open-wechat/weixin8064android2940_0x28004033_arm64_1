package he5;

import java.util.AbstractList;
import java.util.RandomAccess;

/* loaded from: classes15.dex */
public final class x extends AbstractList implements RandomAccess {

    /* renamed from: d */
    public final /* synthetic */ y f261053d;

    public x(y yVar, n nVar) {
        this.f261053d = yVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        y yVar = this.f261053d;
        v vVar = yVar.f261056b;
        o0 o0Var = yVar.f261055a;
        y.a(i16, o0Var.f261019c.f261013f);
        return vVar.get(yVar.f261057c.getInt(o0Var.f261019c.f261014g + (i16 * 4)));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f261053d.f261055a.f261019c.f261013f;
    }
}
