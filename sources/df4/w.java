package df4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.oi3;

/* loaded from: classes6.dex */
public class w implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ af4.o f211069a;

    public w(y yVar, af4.o oVar) {
        this.f211069a = oVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.WeCoinManagerImplement", "CgiGetWecoinBalanceRequest errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        boolean zH = ff4.h.h(fVar);
        af4.o oVar = this.f211069a;
        if (zH) {
            if (oVar == null) {
                return null;
            }
            oVar.a(fVar.f66520a, fVar.f66521b, fVar.f66522c);
            return null;
        }
        oi3 oi3Var = (oi3) fVar.f66523d;
        oi3Var.f406583e = false;
        if (oVar == null) {
            return null;
        }
        m2.j("MicroMsg.WeCoinManagerImplement", "CgiGetWecoinBalanceRequest response.balance: %s newUserDiscount: %s", Long.valueOf(oi3Var.f406582d), Boolean.valueOf(oi3Var.f406583e));
        ff4.h.l(oi3Var.f406582d);
        oVar.onSuccess(oi3Var);
        return null;
    }
}
