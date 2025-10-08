package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.plugin.appbrand.jsapi.ff;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/share/a2;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class a2 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof ShareFileToConversationRequest)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareFileMessage", "handleRequest, request is not ShareFileToConversationRequest", null);
            return;
        }
        ShareFileToConversationRequest shareFileToConversationRequest = (ShareFileToConversationRequest) appBrandProxyUIProcessTask$ProcessRequest;
        if (shareFileToConversationRequest.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String().length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareFileMessage", "handleRequest, fail since filePath is empty", null);
            o2 o2Var = p2.f78312e;
            finishProcess(new ShareToConversationResult(2));
            return;
        }
        String fileName = ff.a(shareFileToConversationRequest.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String(), shareFileToConversationRequest.getFileExt(), shareFileToConversationRequest.getCom.tencent.tmassistantsdk.downloadservice.DownloadInfo.FILENAME java.lang.String());
        int i16 = x1.f78430a;
        MMActivity activityContext = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
        String filePath = shareFileToConversationRequest.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String();
        ChatToolParams params = shareFileToConversationRequest.getChatToolParams();
        z1 z1Var = new z1(this);
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(params, "params");
        u1 u1Var = new u1(z1Var, activityContext, fileName, filePath, params);
        r6 r6Var = new r6(z7.a(filePath));
        Long lValueOf = r6Var.m() ? Long.valueOf(r6Var.z()) : null;
        if (lValueOf == null || 0 >= lValueOf.longValue()) {
            tw4.e1.x(activityContext, activityContext.getString(R.string.ccu), "", activityContext.getString(R.string.fz1), new v1(u1Var, lValueOf));
            return;
        }
        long j16 = ho.c.j();
        if (j16 < lValueOf.longValue()) {
            tw4.e1.x(activityContext, activityContext.getString(R.string.a0m, x8.e0(j16)), "", activityContext.getString(R.string.fz1), new w1(u1Var, lValueOf));
        } else {
            u1Var.invoke(Boolean.TRUE, lValueOf);
        }
    }
}
