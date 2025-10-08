package df4;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.qi3;

/* loaded from: classes6.dex */
public final class l0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ n0 f211007a;

    public l0(n0 n0Var) {
        this.f211007a = n0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WeCoinRechargeViewModel", "getWecoinPageInfoRequest errorType: " + fVar.f66520a + ", errorCode: " + fVar.f66521b + ", errorMsg: " + fVar.f66522c, null);
        boolean zH = ff4.h.h(fVar);
        n0 n0Var = this.f211007a;
        if (zH) {
            if (n0Var.f211033o == null) {
                n0Var.f211031m.postValue(new a(fVar.f66520a, fVar.f66521b, fVar.f66522c, null, 8, null));
            }
            n0Var.A3(3, fVar.f66521b, fVar.f66522c);
        } else {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 == null) {
                if (n0Var.f211033o == null) {
                    n0Var.f211031m.postValue(new a(3, -1, "", null, 8, null));
                }
                n0Var.A3(3, 3, "callback resp is null");
            } else {
                qi3 qi3Var = (qi3) fVar2;
                ff4.h.k("MicroMsg.WeCoinRechargeViewModel", qi3Var);
                n0Var.f211027f.postValue(new j(qi3Var.f408289h, qi3Var.f408286e));
                n0Var.f211026e.postValue(Long.valueOf(qi3Var.f408285d));
                n0Var.f211028g.postValue(qi3Var.f408290i);
                n0Var.f211029h.postValue(qi3Var.f408287f);
                n0Var.f211030i.postValue(qi3Var.f408291m);
                n0Var.f211032n.postValue(new j0(qi3Var.f408292n, qi3Var.f408293o));
                n0Var.f211037s.postValue(qi3Var.f408294p);
                n0Var.f211033o = qi3Var;
                ff4.h.l(qi3Var.f408285d);
                n0Var.f211034p.postValue(Boolean.valueOf(((y) ((af4.i) j1.s(af4.i.class))).c()));
                n0Var.A3(3, 0, "");
            }
        }
        return oh5.f0.f319900a;
    }
}
