package nc1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;

/* loaded from: classes8.dex */
public class c0 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309813a;

    public c0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309813a = appBrandIDCardUI;
    }

    public static void a(c0 c0Var, String str) {
        AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
        e1.J(appBrandIDCardUI, false, str, "", appBrandIDCardUI.getString(R.string.f46059kh), "", new q(c0Var), new r(c0Var));
    }

    public void b() throws JSONException {
        m2.j("MicroMsg.AppBrandIDCardUI", "verifyPassword", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        AppBrandIDCardUI appBrandIDCardUI = this.f309813a;
        g0Var.c(14943, appBrandIDCardUI.f84306f, 2, appBrandIDCardUI.f84313p.f415499s);
        if (appBrandIDCardUI.f84313p.f415500t == null) {
            m2.e("MicroMsg.AppBrandIDCardUI", "showAuthorizeUserIDResp.verify_pay_req is null", null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", appBrandIDCardUI.f84313p.f415500t.f405009d);
            jSONObject.put("timeStamp", appBrandIDCardUI.f84313p.f415500t.f405010e);
            jSONObject.put("nonceStr", appBrandIDCardUI.f84313p.f415500t.f405011f);
            jSONObject.put("package", appBrandIDCardUI.f84313p.f415500t.f405012g);
            jSONObject.put("signType", appBrandIDCardUI.f84313p.f415500t.f405013h);
            jSONObject.put("paySign", appBrandIDCardUI.f84313p.f415500t.f405014i);
            g0Var.c(14943, appBrandIDCardUI.f84306f, 3, appBrandIDCardUI.f84313p.f415499s);
            AppBrandJsApiPayService.INSTANCE.verifyPassword(appBrandIDCardUI, null, jSONObject, new n(this));
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandIDCardUI", e16, "", new Object[0]);
        }
    }
}
