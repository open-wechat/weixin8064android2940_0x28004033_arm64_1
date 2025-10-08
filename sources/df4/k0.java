package df4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.qi3;

/* loaded from: classes6.dex */
public final class k0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f211000a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f211001b;

    public k0(n0 n0Var, di5.l lVar) {
        this.f211000a = n0Var;
        this.f211001b = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WeCoinRechargeViewModel", "getWecoinPageInfoRequest errorType: " + fVar.f66520a + ", errorCode: " + fVar.f66521b + ", errorMsg: " + fVar.f66522c, null);
        n0 n0Var = this.f211000a;
        n0Var.f211036r.postValue(Boolean.FALSE);
        boolean zH = ff4.h.h(fVar);
        di5.l lVar = this.f211001b;
        if (zH) {
            Long l16 = (Long) n0Var.f211026e.getValue();
            if (l16 != null && l16.longValue() == 0) {
                z = false;
            }
            lVar.invoke(Boolean.valueOf(z));
        } else {
            lVar.invoke(Boolean.valueOf(((qi3) fVar.f66523d).f408285d != 0));
        }
        return oh5.f0.f319900a;
    }
}
