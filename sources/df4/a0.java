package df4;

import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.api.IAPMidasPayCallBack;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.c1;

/* loaded from: classes10.dex */
public final class a0 implements IAPMidasPayCallBack {

    /* renamed from: a, reason: collision with root package name */
    public final String f210942a;

    /* renamed from: b, reason: collision with root package name */
    public final af4.n f210943b;

    /* renamed from: c, reason: collision with root package name */
    public final String f210944c;

    public a0(String str, af4.n info, String uniqueID) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(uniqueID, "uniqueID");
        this.f210942a = str;
        this.f210943b = info;
        this.f210944c = uniqueID;
    }

    @Override // com.tencent.midas.api.IAPMidasPayCallBack
    public void MidasPayCallBack(APMidasResponse aPMidasResponse) {
        if (aPMidasResponse != null) {
            m2.j("MicroMsg.WeCoinMidasInitializer", "MidasPayCallBack: resultCode: " + aPMidasResponse.resultCode + ", resultMsg: " + aPMidasResponse.resultMsg + ", realSaveNum: " + aPMidasResponse.realSaveNum + ", payChannel: " + aPMidasResponse.payChannel + ", payState: " + aPMidasResponse.payState + ",provideState: " + aPMidasResponse.provideState, null);
            int i16 = aPMidasResponse.resultCode;
            af4.n nVar = this.f210943b;
            if (i16 == 0) {
                a(4, 3, i16, aPMidasResponse.resultMsg);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 24);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("pay_coin_success", null, c1.j(new oh5.l("coin_report_session_id", af4.r.f2940c), new oh5.l("coin_business_id", Integer.valueOf(af4.r.f2938a))), 25955);
                af4.o oVar = nVar.f2919d;
                if (oVar != null) {
                    oVar.onSuccess(null);
                    return;
                }
                return;
            }
            if (i16 != 2) {
                af4.o oVar2 = nVar.f2919d;
                if (oVar2 != null) {
                    oVar2.a(3, i16, aPMidasResponse.resultMsg);
                }
                a(4, 3, aPMidasResponse.resultCode, aPMidasResponse.resultMsg);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 25);
                return;
            }
            a(4, 3, i16, aPMidasResponse.resultMsg);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 26);
            String str = this.f210942a;
            if (!(str == null || str.length() == 0)) {
                a(5, 1, 0, "");
                new bf4.a(str).j().i(new z(this));
            }
            af4.o oVar3 = nVar.f2919d;
            if (oVar3 != null) {
                String str2 = aPMidasResponse.resultMsg;
                oVar3.a(3, -3, str2 != null ? str2 : "");
            }
        }
    }

    @Override // com.tencent.midas.api.IAPMidasPayCallBack
    public void MidasPayNeedLogin() {
        m2.j("MicroMsg.WeCoinMidasInitializer", "Midas pay need login:", null);
    }

    public final void a(int i16, int i17, int i18, String str) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        af4.n nVar = this.f210943b;
        g0Var.c(22129, Integer.valueOf(ff4.h.d(nVar.f2916a)), nVar.f2918c, this.f210944c, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
    }
}
