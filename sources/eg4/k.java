package eg4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.ui.r1;
import rf4.g0;
import wq4.yt4;
import wq4.zt4;

/* loaded from: classes9.dex */
public class k extends d1 implements com.tencent.mm.wallet_core.model.t {

    /* renamed from: d, reason: collision with root package name */
    public u0 f221217d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f221218e;

    public k(PayReq payReq, String str, String str2, String str3, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yt4();
        lVar.f66575b = new zt4();
        lVar.f66576c = getUri();
        lVar.f66577d = getType();
        lVar.f66578e = 188;
        lVar.f66579f = 1000000188;
        r1.L(payReq.prepayId);
        lVar.f66581h = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f221218e = oVarA;
        yt4 yt4Var = (yt4) oVarA.f66620a.f66594a;
        yt4Var.f415516d = payReq.appId;
        yt4Var.f415517e = payReq.partnerId;
        yt4Var.f415518f = payReq.prepayId;
        yt4Var.f415519g = payReq.nonceStr;
        yt4Var.f415520h = payReq.timeStamp;
        yt4Var.f415521i = payReq.packageValue;
        yt4Var.f415522m = payReq.sign;
        yt4Var.f415523n = payReq.signType;
        yt4Var.f415524o = str;
        yt4Var.f415527r = str2;
        yt4Var.f415528s = str3;
        yt4Var.f415525p = g0.b();
        yt4Var.f415529t = str4;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f221217d = u0Var;
        return dispatch(sVar, this.f221218e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 397;
    }

    public String getUri() {
        return "/cgi-bin/mmpay-bin/payauthapp";
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        this.f221217d.onSceneEnd(i17, i18, str, this);
    }
}
