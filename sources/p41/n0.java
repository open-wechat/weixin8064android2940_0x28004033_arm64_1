package p41;

import android.text.TextUtils;
import cb1.w0;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1384;
    public static final String NAME = "notifyCameraMessage";

    /* renamed from: g, reason: collision with root package name */
    public w0 f324168g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        m2.j("MicroMsg.JsApiNotifyCameraMessage", "data:%s", jSONObject);
        if (c0Var.p0() == null) {
            m2.e("MicroMsg.JsApiNotifyCameraMessage", "no page context", null);
            return;
        }
        l5 l5VarD0 = c0Var.I0().d0();
        p5 currentPageView = (l5VarD0.getCurrentPage() == null && l5VarD0.getCurrentPage().getCurrentPageView() == null) ? null : l5VarD0.getCurrentPage().getCurrentPageView();
        if (currentPageView == null || currentPageView.getRuntime() == null) {
            m2.e("MicroMsg.JsApiNotifyCameraMessage", "mPageView is null or Runtime is null", null);
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("open", false);
        w0 w0Var = this.f324168g;
        if (w0Var != null) {
            w0Var.dismiss();
            this.f324168g = null;
        }
        if (zOptBoolean) {
            this.f324168g = cb1.c.a(currentPageView.getRuntime()).i(cb1.d.CAMERA);
        }
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, u(str, jSONObject2));
    }
}
