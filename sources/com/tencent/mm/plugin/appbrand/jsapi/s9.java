package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/s9;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "d", "com/tencent/mm/plugin/appbrand/jsapi/r9", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class s9 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d */
    public static final r9 f78016d = new r9(null);

    /* renamed from: e */
    public static final String f78017e = "CheckStrangerTask";

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(request, "request");
        JsApiOpenTextStateMessage$OpenTextStateResult jsApiOpenTextStateMessage$OpenTextStateResult = new JsApiOpenTextStateMessage$OpenTextStateResult();
        if (!(request instanceof JsApiOpenTextStateMessage$OpenTextStateRequest)) {
            com.tencent.mm.sdk.platformtools.m2.s("CheckStrangerTask", "handleRequest, request not instance of ProfileRequest", null);
            finishProcess(jsApiOpenTextStateMessage$OpenTextStateResult);
            return;
        }
        if (!rg0.j1.b().n()) {
            com.tencent.mm.sdk.platformtools.m2.e("CheckStrangerTask", "handleRequest, MMKernel.account().hasLogin() is false", null);
            finishProcess(jsApiOpenTextStateMessage$OpenTextStateResult);
            return;
        }
        String reqData = ((JsApiOpenTextStateMessage$OpenTextStateRequest) request).getReqData();
        if (reqData == null) {
            reqData = "";
        }
        try {
            jSONObject = new JSONObject(reqData);
        } catch (Throwable unused) {
            jSONObject = null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("param") : null;
        if (kotlin.jvm.internal.o.b(jSONObject != null ? jSONObject.optString("action") : null, "openChat")) {
            Context context = getActivityContext();
            if (context == null) {
                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("hashUserName");
                String strOptString2 = jSONObjectOptJSONObject.optString("encodeUserName");
                jSONObjectOptJSONObject.optString("nickName");
                jSONObjectOptJSONObject.optString("headImageURL");
                String strOptString3 = jSONObjectOptJSONObject.optString("sessionId");
                boolean z16 = true;
                String strGa = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).ga(strOptString, 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "openTextStateChatting hashUserName:%s changeUserName:%s", strOptString, strGa);
                if (strGa != null && !wk5.n0.K(strGa)) {
                    z16 = false;
                }
                f64.o oVar = f64.o.f226133a;
                if (z16) {
                    ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
                    String strK = es2.n.k(2);
                    kotlin.jvm.internal.o.f(strK, "getUnsignedMd5UInt(...)");
                    y44.m.f429762g = strK;
                    ((b54.x) bv4.n0.c(b54.x.class)).ga(strOptString3, strOptString2, context);
                    String str = y44.m.f429762g;
                    f64.o.i(oVar, 1L, "0", str == null ? "" : str, 7, null, 2, 0, 0, 0, null, null, null, null, null, 16336, null);
                } else {
                    b54.x xVar = (b54.x) bv4.n0.c(b54.x.class);
                    kotlin.jvm.internal.o.d(strGa);
                    xVar.ma(context, strGa);
                    ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
                    String strK2 = es2.n.k(2);
                    kotlin.jvm.internal.o.f(strK2, "getUnsignedMd5UInt(...)");
                    f64.o.i(oVar, 6L, null, strK2, 10, null, 0, 0, 0, 0, strGa, null, null, null, null, 15858, null);
                }
            }
            finishProcess(jsApiOpenTextStateMessage$OpenTextStateResult);
        }
    }
}
