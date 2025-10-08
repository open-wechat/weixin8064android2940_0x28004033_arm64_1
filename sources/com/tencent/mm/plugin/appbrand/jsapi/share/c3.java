package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.plugin.appbrand.jsapi.gf;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/share/c3;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class c3 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof ShareVideoToConversationRequest)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "handleRequest, request is not ShareVideoToConversationRequest", null);
            return;
        }
        ShareVideoToConversationRequest shareVideoToConversationRequest = (ShareVideoToConversationRequest) appBrandProxyUIProcessTask$ProcessRequest;
        if (shareVideoToConversationRequest.getVideoPath().length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "handleRequest, fail since videoPath is empty", null);
            o2 o2Var = p2.f78312e;
            finishProcess(new ShareToConversationResult(2));
            return;
        }
        int i16 = z2.f78440a;
        MMActivity activityContext = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
        String videoPath = shareVideoToConversationRequest.getVideoPath();
        String thumbPath = shareVideoToConversationRequest.getThumbPath();
        ChatToolParams params = shareVideoToConversationRequest.getChatToolParams();
        b3 b3Var = new b3(this);
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(params, "params");
        v2 v2Var = new v2(b3Var, videoPath, thumbPath, activityContext, params);
        int iB = gf.b(videoPath);
        if (iB <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "isVideoLegal2Share, durationS: " + iB, null);
            v2Var.invoke(Boolean.FALSE, null);
            return;
        }
        r6 r6Var = new r6(z7.a(videoPath));
        Long lValueOf = r6Var.m() ? Long.valueOf(r6Var.z()) : null;
        if (lValueOf == null || 0 >= lValueOf.longValue()) {
            tw4.e1.x(activityContext, activityContext.getString(R.string.fje), "", activityContext.getString(R.string.fz1), new x2(v2Var));
        } else if (ho.c.k() < lValueOf.longValue()) {
            tw4.e1.x(activityContext, activityContext.getString(R.string.fjz), "", activityContext.getString(R.string.fz1), new y2(v2Var));
        } else {
            v2Var.invoke(Boolean.TRUE, new r2(iB));
        }
    }
}
