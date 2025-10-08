package com.tencent.mm.feature.wxpay;

import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.api.IAPMidasPayCallBack;
import com.tencent.mm.sdk.platformtools.m2;
import gc0.o;

/* loaded from: classes12.dex */
public class l implements IAPMidasPayCallBack {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f63887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63888b;

    public l(m mVar, o oVar, String str) {
        this.f63887a = oVar;
        this.f63888b = str;
    }

    @Override // com.tencent.midas.api.IAPMidasPayCallBack
    public void MidasPayCallBack(APMidasResponse aPMidasResponse) {
        o oVar = this.f63887a;
        if (oVar == null) {
            m2.e("MicroMsg.WxPayMidasFeatureService", "midasDirectPay callBack is null", null);
            return;
        }
        if (aPMidasResponse == null) {
            m2.e("MicroMsg.WxPayMidasFeatureService", "midasDirectPay MidasPayCallBack apMidasResponse is null", null);
            ((ux.m) oVar).a(-2, "apMidasResponse is null");
        } else {
            m2.j("MicroMsg.WxPayMidasFeatureService", "midasDirectPay callBack resultCode:%s resultMsg:%s req payinfo:%s ", Integer.valueOf(aPMidasResponse.resultCode), aPMidasResponse.resultMsg, this.f63888b);
            ((ux.m) oVar).a(aPMidasResponse.resultCode, aPMidasResponse.resultMsg);
        }
    }

    @Override // com.tencent.midas.api.IAPMidasPayCallBack
    public void MidasPayNeedLogin() {
        m2.j("MicroMsg.WxPayMidasFeatureService", "Midas pay need login", null);
    }
}
