package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/m;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "", "d", "Ljava/lang/String;", "TAG", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class m extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d, reason: from kotlin metadata */
    private final String TAG = "MicroMsg.EnterWCCoinHomePageTask";

    private static final void a(EnterWCCoinHomePageResult enterWCCoinHomePageResult, m mVar) {
        enterWCCoinHomePageResult.getClass();
        enterWCCoinHomePageResult.f78827d = "fail";
        mVar.finishProcess(enterWCCoinHomePageResult);
    }

    private static final void b(EnterWCCoinHomePageResult enterWCCoinHomePageResult, m mVar) {
        enterWCCoinHomePageResult.getClass();
        enterWCCoinHomePageResult.f78827d = "ok";
        mVar.finishProcess(enterWCCoinHomePageResult);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        EnterWCCoinHomePageResult enterWCCoinHomePageResult = new EnterWCCoinHomePageResult();
        if (!(request instanceof EnterWCCoinHomePageRequest)) {
            m2.s(this.TAG, "handleRequest, request not instance of ConsumeWCCoinRequest", null);
            a(enterWCCoinHomePageResult, this);
            return;
        }
        if (((EnterWCCoinHomePageRequest) request).getBusinessId().length() == 0) {
            a(enterWCCoinHomePageResult, this);
        } else {
            ((df4.y) ((af4.i) j1.s(af4.i.class))).i(getActivityContext());
            b(enterWCCoinHomePageResult, this);
        }
    }
}
