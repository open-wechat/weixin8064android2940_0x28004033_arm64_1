package wi5;

import java.util.Collection;
import java.util.List;
import kk5.c2;

/* loaded from: classes14.dex */
public final class k implements c2 {

    /* renamed from: a */
    public final /* synthetic */ l f392369a;

    public k(l lVar) {
        this.f392369a = lVar;
    }

    @Override // kk5.c2
    public Collection a() {
        Collection collectionA = ((ik5.p0) this.f392369a).v0().w0().a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        return collectionA;
    }

    @Override // kk5.c2
    public List getParameters() {
        List list = ((ik5.p0) this.f392369a).f270757v;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.o.o("typeConstructorParameters");
        throw null;
    }

    @Override // kk5.c2
    public qi5.o h() {
        return ak5.f.e(this.f392369a);
    }

    @Override // kk5.c2
    public ti5.j i() {
        return this.f392369a;
    }

    @Override // kk5.c2
    public boolean j() {
        return true;
    }

    public String toString() {
        return "[typealias " + this.f392369a.getName().h() + ']';
    }
}
