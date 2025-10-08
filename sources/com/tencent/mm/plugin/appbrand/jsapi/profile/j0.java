package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;
import wq4.pk5;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/profile/j0;", "Lcom/tencent/mm/plugin/appbrand/jsapi/profile/c0;", "Landroid/content/Context;", "context", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Lo60/f0;", "callback", "Lo60/a;", "b", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class j0 extends c0 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.profile.c0
    public o60.a b(Context context, AppBrandProxyUIProcessTask$ProcessRequest request, o60.f0 callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (((o60.b0) n0.c(o60.b0.class)) == null) {
            return null;
        }
        pk5 pk5Var = new pk5();
        ReqJumpToProfileRequest reqJumpToProfileRequest = request instanceof ReqJumpToProfileRequest ? (ReqJumpToProfileRequest) request : null;
        pk5Var.fromJson(reqJumpToProfileRequest != null ? reqJumpToProfileRequest.getReqJsonStr() : null);
        q60.b bVar = new q60.b(context, pk5Var, callback);
        bVar.d();
        return bVar;
    }
}
