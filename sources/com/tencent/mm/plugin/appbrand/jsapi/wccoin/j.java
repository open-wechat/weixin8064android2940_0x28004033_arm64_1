package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import rg0.j1;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/j;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "", "d", "Ljava/lang/String;", "TAG", "", "e", "Ljava/lang/Object;", "logic", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class j extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d, reason: from kotlin metadata */
    private final String TAG = "MicroMsg.ConsumeWCCoinTask";

    /* renamed from: e, reason: from kotlin metadata */
    private Object logic;

    public static final void g(ConsumeWCCoinResult consumeWCCoinResult, j jVar) {
        consumeWCCoinResult.getClass();
        consumeWCCoinResult.f78824d = "cancel";
        jVar.finishProcess(consumeWCCoinResult);
    }

    public static final void h(ConsumeWCCoinResult consumeWCCoinResult, j jVar) {
        consumeWCCoinResult.getClass();
        consumeWCCoinResult.f78824d = "fail";
        jVar.finishProcess(consumeWCCoinResult);
    }

    public static final void i(ConsumeWCCoinResult consumeWCCoinResult, j jVar) {
        consumeWCCoinResult.getClass();
        consumeWCCoinResult.f78824d = "insufficient";
        jVar.finishProcess(consumeWCCoinResult);
    }

    public static final void j(ConsumeWCCoinResult consumeWCCoinResult, j jVar) {
        consumeWCCoinResult.getClass();
        consumeWCCoinResult.f78824d = "intercept";
        jVar.finishProcess(consumeWCCoinResult);
    }

    public static final void k(ConsumeWCCoinResult consumeWCCoinResult, j jVar, String str) {
        consumeWCCoinResult.getClass();
        consumeWCCoinResult.f78824d = "ok";
        kotlin.jvm.internal.o.g(str, "<set-?>");
        consumeWCCoinResult.f78825e = str;
        jVar.finishProcess(consumeWCCoinResult);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        ConsumeWCCoinResult consumeWCCoinResult = new ConsumeWCCoinResult();
        if (!(request instanceof ConsumeWCCoinRequest)) {
            m2.s(this.TAG, "handleRequest, request not instance of ConsumeWCCoinRequest", null);
            h(consumeWCCoinResult, this);
            return;
        }
        ConsumeWCCoinRequest consumeWCCoinRequest = (ConsumeWCCoinRequest) request;
        int iA = d8.a(consumeWCCoinRequest.getBusinessId());
        MMActivity activityContext = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
        ge4.l lVar = new ge4.l(iA, activityContext, new g(this, consumeWCCoinResult), new h(consumeWCCoinResult, this), new i(consumeWCCoinResult, this));
        if (consumeWCCoinRequest.getMode() == 2) {
            lVar.f237858f = ge4.k.f237850e;
            String productTitle = consumeWCCoinRequest.getProductTitle();
            kotlin.jvm.internal.o.g(productTitle, "<set-?>");
            lVar.f237860h = productTitle;
            String productTitleInsufficient = consumeWCCoinRequest.getProductTitleInsufficient();
            kotlin.jvm.internal.o.g(productTitleInsufficient, "<set-?>");
            lVar.f237861i = productTitleInsufficient;
            lVar.f237862j = consumeWCCoinRequest.getProductWecoinPrice();
            String productWecoinRealPrice = consumeWCCoinRequest.getProductWecoinRealPrice();
            kotlin.jvm.internal.o.g(productWecoinRealPrice, "<set-?>");
            lVar.f237863k = productWecoinRealPrice;
            if (consumeWCCoinRequest.getConsumeTipsWording().length() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray(((ConsumeWCCoinRequest) request).getConsumeTipsWording());
                    boolean z16 = x8.f182599a;
                    int length = jSONArray.length();
                    String[] strArr = new String[length];
                    for (int i16 = 0; i16 < length; i16++) {
                        strArr[i16] = jSONArray.optString(i16);
                    }
                    lVar.f237864l = ph5.z.u0(strArr);
                } catch (JSONException unused) {
                    m2.j(this.TAG, "json parse fail", null);
                    h(consumeWCCoinResult, this);
                    return;
                }
            }
            if (consumeWCCoinRequest.getConsumeButtonTitle().length() > 0) {
                String consumeButtonTitle = consumeWCCoinRequest.getConsumeButtonTitle();
                kotlin.jvm.internal.o.g(consumeButtonTitle, "<set-?>");
                lVar.f237865m = consumeButtonTitle;
            }
            if (consumeWCCoinRequest.getConsumeButtonTitleInsufficient().length() > 0) {
                String consumeButtonTitleInsufficient = consumeWCCoinRequest.getConsumeButtonTitleInsufficient();
                kotlin.jvm.internal.o.g(consumeButtonTitleInsufficient, "<set-?>");
                lVar.f237866n = consumeButtonTitleInsufficient;
            }
            if (consumeWCCoinRequest.getAgreementSelected() == 0) {
                lVar.f237867o = false;
            } else if (consumeWCCoinRequest.getAgreementSelected() == 1) {
                lVar.f237867o = true;
            }
            if (consumeWCCoinRequest.getAgreementString().length() > 0) {
                String agreementString = consumeWCCoinRequest.getAgreementString();
                kotlin.jvm.internal.o.g(agreementString, "<set-?>");
                lVar.f237868p = agreementString;
            }
        }
        lVar.f237859g = Base64.decode(consumeWCCoinRequest.getBuff(), 2);
        ((df4.y) ((af4.i) j1.s(af4.i.class))).getClass();
        cf4.u uVar = new cf4.u(lVar);
        uVar.f();
        this.logic = uVar;
    }
}
