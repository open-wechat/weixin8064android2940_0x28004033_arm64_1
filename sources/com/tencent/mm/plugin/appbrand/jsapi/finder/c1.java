package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/finder/c1;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "d", "com/tencent/mm/plugin/appbrand/jsapi/finder/a1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class c1 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d */
    public static final a1 f76412d = new a1(null);

    /* renamed from: e */
    public static final String f76413e = "CheckStrangerTask";

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(request, "request");
        if (request instanceof JsApiShowFinderLiveToast$ShowLoadingDialogRequest) {
            String reqData = ((JsApiShowFinderLiveToast$ShowLoadingDialogRequest) request).getReqData();
            if (reqData == null) {
                reqData = "";
            }
            try {
                jSONObject = new JSONObject(reqData);
            } catch (Throwable unused) {
                jSONObject = null;
            }
            String strOptString = jSONObject != null ? jSONObject.optString("toastContent") : null;
            if (strOptString == null) {
                strOptString = "\u6b63\u5728\u52a0\u8f7d";
            }
            Number numberValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("duration")) : 2000L;
            r3 r3VarD = r3.d(getActivityContext(), strOptString, true, 3, null);
            r3VarD.show();
            x3.i(new b1(r3VarD, this), numberValueOf.longValue());
        }
    }
}
