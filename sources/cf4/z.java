package cf4;

import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.api.IAPMidasPayCallBack;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes10.dex */
public final class z implements IAPMidasPayCallBack {

    /* renamed from: a */
    public final /* synthetic */ e0 f23483a;

    public z(e0 e0Var) {
        this.f23483a = e0Var;
    }

    @Override // com.tencent.midas.api.IAPMidasPayCallBack
    public void MidasPayCallBack(APMidasResponse aPMidasResponse) {
        e0 e0Var = this.f23483a;
        r3 r3Var = e0Var.f23417b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e0Var.f23417b = null;
        ge4.m mVar = e0Var.f23416a;
        if (aPMidasResponse == null) {
            mVar.f237871c.invoke(new ge4.n(ge4.p.f237874d));
            return;
        }
        m2.j("WeCoinSubscribeLogic", "MidasPayCallBack: resultCode: " + aPMidasResponse.resultCode + ", resultMsg: " + aPMidasResponse.resultMsg, null);
        int i16 = aPMidasResponse.resultCode;
        if (i16 == 0) {
            mVar.f237871c.invoke(new ge4.n(ge4.p.f237876f));
        } else if (i16 != 2) {
            mVar.f237871c.invoke(new ge4.n(ge4.p.f237874d));
        } else {
            mVar.f237871c.invoke(new ge4.n(ge4.p.f237875e));
        }
    }

    @Override // com.tencent.midas.api.IAPMidasPayCallBack
    public void MidasPayNeedLogin() {
        m2.j("WeCoinSubscribeLogic", "Midas pay need login", null);
        e0 e0Var = this.f23483a;
        r3 r3Var = e0Var.f23417b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e0Var.f23417b = null;
        e0Var.f23416a.f237871c.invoke(new ge4.n(ge4.p.f237874d));
    }
}
