package df4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.si3;

/* loaded from: classes10.dex */
public final class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f210968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f210969b;

    public g(h hVar, int i16) {
        this.f210968a = hVar;
        this.f210969b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.RechargeProductsDialogViewModel", "getWecoinPriceListInfo errorType: " + fVar.f66520a + ", errorCode: " + fVar.f66521b + ", errorMsg: " + fVar.f66522c, null);
        h hVar = this.f210968a;
        hVar.f210977i = null;
        ff4.a.a(hVar.f210975g, Boolean.FALSE);
        boolean zH = ff4.h.h(fVar);
        androidx.lifecycle.j0 j0Var = hVar.f210973e;
        androidx.lifecycle.j0 j0Var2 = hVar.f210976h;
        if (zH) {
            if (j0Var2.getValue() == null) {
                ff4.a.a(j0Var, new a(fVar.f66520a, fVar.f66521b, fVar.f66522c, null, 8, null));
                hVar.C3();
            }
            hVar.A3(8, 3, fVar.f66521b, fVar.f66522c);
        } else {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 == null) {
                if (j0Var2.getValue() == null) {
                    ff4.a.a(j0Var, new a(3, -1, "", null, 8, null));
                    hVar.C3();
                }
                hVar.A3(8, 3, 3, "callback resp is null");
            } else {
                si3 si3Var = (si3) fVar2;
                ff4.h.k("MicroMsg.RechargeProductsDialogViewModel", si3Var);
                hVar.f210978m = si3Var.f409886g;
                j0Var2.postValue(si3Var);
                ah0.v.J(null, new ff4.g(si3Var, this.f210969b));
                hVar.A3(8, 3, 0, "");
            }
        }
        return oh5.f0.f319900a;
    }
}
