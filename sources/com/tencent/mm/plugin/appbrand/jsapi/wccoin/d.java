package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/d;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "", "d", "Ljava/lang/String;", "TAG", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class d extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d, reason: from kotlin metadata */
    private final String TAG = "MicroMsg.BuyWCCoinTask";

    public static final void e(BuyWCCoinResult buyWCCoinResult, d dVar) {
        buyWCCoinResult.getClass();
        buyWCCoinResult.f78811d = "cancel";
        dVar.finishProcess(buyWCCoinResult);
    }

    public static final void f(BuyWCCoinResult buyWCCoinResult, d dVar) {
        buyWCCoinResult.getClass();
        buyWCCoinResult.f78811d = "fail";
        dVar.finishProcess(buyWCCoinResult);
    }

    public static final void g(BuyWCCoinResult buyWCCoinResult, d dVar) {
        buyWCCoinResult.getClass();
        buyWCCoinResult.f78811d = "ok";
        dVar.finishProcess(buyWCCoinResult);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        BuyWCCoinResult buyWCCoinResult = new BuyWCCoinResult();
        if (!(request instanceof BuyWCCoinRequest)) {
            m2.s(this.TAG, "handleRequest, request not instance of BuyWCCoinRequest", null);
            f(buyWCCoinResult, this);
            return;
        }
        c cVar = new c(this, buyWCCoinResult);
        BuyWCCoinRequest buyWCCoinRequest = (BuyWCCoinRequest) request;
        if ((buyWCCoinRequest.getMode().length() == 0) || kotlin.jvm.internal.o.b(buyWCCoinRequest.getMode(), "1")) {
            af4.n nVar = new af4.n();
            nVar.f2917b = buyWCCoinRequest.getBusinessId();
            nVar.f2916a = buyWCCoinRequest.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
            af4.l.a(buyWCCoinRequest.getPanelShowType());
            nVar.f2918c = "";
            nVar.f2919d = cVar;
            nVar.f2922g = af4.m.COMMON_CHARGE;
            nVar.f2926k = buyWCCoinRequest.getDiffWeCoinCount();
            ((df4.y) ((af4.i) j1.s(af4.i.class))).d(getActivityContext(), nVar);
            return;
        }
        if (!kotlin.jvm.internal.o.b(buyWCCoinRequest.getMode(), "2")) {
            m2.j(this.TAG, "mode not right", null);
            f(buyWCCoinResult, this);
            return;
        }
        if (buyWCCoinRequest.getCustomCount().length() == 0) {
            m2.j(this.TAG, "[WeCoin] doBuyWCCoin customCount is null", null);
            f(buyWCCoinResult, this);
            return;
        }
        if (buyWCCoinRequest.getProductId().length() == 0) {
            m2.j(this.TAG, "[WeCoin] doBuyWCCoin productId is null", null);
            f(buyWCCoinResult, this);
            return;
        }
        if (buyWCCoinRequest.getAgreementVersion().length() == 0) {
            m2.j(this.TAG, "[WeCoin] doBuyWCCoin agreementVersion is null", null);
            f(buyWCCoinResult, this);
            return;
        }
        af4.n nVar2 = new af4.n();
        nVar2.f2917b = buyWCCoinRequest.getBusinessId();
        nVar2.f2921f = buyWCCoinRequest.getProductId();
        nVar2.f2923h = Long.parseLong(buyWCCoinRequest.getCustomCount());
        nVar2.f2920e = Integer.parseInt(buyWCCoinRequest.getAgreementVersion());
        nVar2.f2916a = buyWCCoinRequest.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
        nVar2.f2918c = "";
        nVar2.f2919d = cVar;
        nVar2.f2922g = af4.m.DIRECT_CHARGE;
        af4.l.a(buyWCCoinRequest.getPanelShowType());
        nVar2.f2926k = buyWCCoinRequest.getDiffWeCoinCount();
        ((df4.y) ((af4.i) j1.s(af4.i.class))).d(getActivityContext(), nVar2);
    }
}
