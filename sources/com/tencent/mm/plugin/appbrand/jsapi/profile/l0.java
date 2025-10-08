package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/profile/l0;", "Lcom/tencent/mm/plugin/appbrand/jsapi/profile/c0;", "Landroid/content/Context;", "context", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Lo60/f0;", "callback", "Lo60/a;", "b", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class l0 extends c0 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.profile.c0
    public o60.a b(Context context, AppBrandProxyUIProcessTask$ProcessRequest request, o60.f0 callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        o60.b0 b0Var = (o60.b0) n0.c(o60.b0.class);
        if (b0Var == null) {
            return null;
        }
        boolean z16 = request instanceof UrlJumpToProfileRequest;
        UrlJumpToProfileRequest urlJumpToProfileRequest = z16 ? (UrlJumpToProfileRequest) request : null;
        String dataUrl = urlJumpToProfileRequest != null ? urlJumpToProfileRequest.getDataUrl() : null;
        UrlJumpToProfileRequest urlJumpToProfileRequest2 = z16 ? (UrlJumpToProfileRequest) request : null;
        int i16 = urlJumpToProfileRequest2 != null ? urlJumpToProfileRequest2.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() : 3;
        UrlJumpToProfileRequest urlJumpToProfileRequest3 = z16 ? (UrlJumpToProfileRequest) request : null;
        return ((n60.k) b0Var).ga(context, dataUrl, i16, null, urlJumpToProfileRequest3 != null ? urlJumpToProfileRequest3.getBizInfo() : null, false, callback);
    }
}
