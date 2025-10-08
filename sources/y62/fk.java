package y62;

import wq4.i47;

/* loaded from: classes.dex */
public final class fk implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ nk f430645d;

    public fk(nk nkVar) {
        this.f430645d = nkVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        nk nkVar = this.f430645d;
        com.tencent.mm.sdk.platformtools.m2.j(nkVar.f431342p, "[guideResultData] pair = " + lVar, null);
        if (((Boolean) lVar.f319907d).booleanValue()) {
            nk.Y3(nkVar);
        } else {
            nkVar.e4(false, (i47) lVar.f319908e, true);
        }
        nkVar.f431347u.postValue(lVar.f319907d);
        kotlinx.coroutines.q2 q2Var = nkVar.f431351y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        nkVar.f431351y = ld2.u.p(nkVar, null, null, new bk(nkVar, "guideResultData.observe", null), 3, null);
    }
}
