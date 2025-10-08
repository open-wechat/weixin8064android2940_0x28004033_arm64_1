package aj2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class j implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ int f3993a;

    public j(int i16) {
        this.f3993a = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a != 0 || fVar.f66521b != 0 || fVar.f66523d == null) {
            m2.e("FinderSearchRelPreLoader", "get feed error", null);
            return f0.f319900a;
        }
        e eVarA = e.f3982c.a(this.f3993a, true);
        if (eVarA == null) {
            return null;
        }
        synchronized (eVarA) {
            qp2.a aVar = (qp2.a) fVar.f66525f;
            zq0 zq0Var = (zq0) fVar.f66523d;
            if ((aVar != null ? aVar.f338737t : null) != null && zq0Var != null) {
                eVarA.f3985b.add(new a(aVar.f338737t, zq0Var));
            }
            if (eVarA.f3985b.size() == eVarA.f3984a && (!eVarA.f3985b.isEmpty())) {
                m2.j("FinderSearchRelBatchLoadObjectCache", "remove first %d", Integer.valueOf(eVarA.f3984a));
                eVarA.f3985b.removeFirst();
            }
        }
        return f0.f319900a;
    }
}
