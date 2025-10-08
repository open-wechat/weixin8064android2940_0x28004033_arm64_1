package df4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class z implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ a0 f211071a;

    public z(a0 a0Var) {
        this.f211071a = a0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f211071a.a(5, 3, fVar.f66521b, fVar.f66522c);
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            m2.j("MicroMsg.WeCoinMidasInitializer", "cancelWecoinRechargeRequest errorType: " + fVar.f66520a + ", errorCode: " + fVar.f66521b + ", errorMsg: " + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
