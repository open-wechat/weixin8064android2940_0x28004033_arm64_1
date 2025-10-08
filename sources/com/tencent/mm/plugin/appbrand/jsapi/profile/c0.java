package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H$J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015J\b\u0010\r\u001a\u00020\fH\u0014\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/profile/c0;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Landroid/content/Context;", "context", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Lo60/f0;", "callback", "Lo60/a;", "b", "Loh5/f0;", "handleRequest", "", "shouldOverrideExitAnimation", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public abstract class c0 extends com.tencent.mm.plugin.appbrand.ipc.v {
    public abstract o60.a b(Context context, AppBrandProxyUIProcessTask$ProcessRequest request, o60.f0 callback);

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (appBrandProxyUIProcessTask$ProcessRequest == null) {
            m2.s("MicroMsg.AppBrand.OpenWeComUserProfile", "handleRequest, request is null", null);
            finishProcess(new JumpToProfileResult(z.f77947h, ""));
            return;
        }
        r3 r3VarG = r3.g(getActivityContext(), getActivityContext().getString(R.string.ggd), true, 3, null);
        m2.j("MicroMsg.AppBrand.OpenWeComUserProfile", "handleRequest, jumpToProfile", null);
        MMActivity activityContext = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
        o60.a aVarB = b(activityContext, appBrandProxyUIProcessTask$ProcessRequest, new b0(this, r3VarG));
        if (aVarB != null) {
            r3VarG.setOnCancelListener(new a0(this, aVarB));
            return;
        }
        m2.e("MicroMsg.AppBrand.OpenWeComUserProfile", "handleRequest, jumpProfileTask is null", null);
        finishProcess(new JumpToProfileResult(z.f77947h, ""));
        r3VarG.dismiss();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public boolean shouldOverrideExitAnimation() {
        return true;
    }
}
