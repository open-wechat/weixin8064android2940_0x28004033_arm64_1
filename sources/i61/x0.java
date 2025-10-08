package i61;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "waitVoIPChat";

    /* renamed from: g */
    public String f267288g = "";

    /* renamed from: h */
    public r11.f f267289h = null;

    /* renamed from: i */
    public final k1 f267290i = new k1();

    /* renamed from: m */
    public volatile boolean f267291m = false;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        boolean zOptBoolean = jSONObject.optBoolean("status", false);
        String appId = c0Var.getAppId();
        this.f267288g = appId;
        m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "appId:%s, data:%s", appId, jSONObject);
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.d(new v0(this, zOptBoolean, c0Var));
        } else {
            m2.j("MicroMsg.OpenVoice.JsApiWaitVoIPChat", "service is null", null);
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
