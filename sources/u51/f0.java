package u51;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sl5;
import wq4.tl5;

/* loaded from: classes8.dex */
public class f0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 507;
    public static final String NAME = "secureTunnel";

    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int i17;
        Intent intent;
        Bundle extras;
        int i18 = i16;
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiSecureTunnel", "start secureTunnel", null);
        d0 d0Var = new d0(this, t8Var, i18);
        p5 p5VarL0 = t8Var.l0();
        String strE1 = p5VarL0 != null ? p5VarL0.e1() : null;
        String appId = t8Var.getAppId();
        Activity activityP0 = t8Var.p0();
        String str = "";
        int i19 = 0;
        if (activityP0 == null || (intent = activityP0.getIntent()) == null || (extras = intent.getExtras()) == null) {
            i17 = 1000;
        } else {
            Object obj = extras.get("key_appbrand_stat_object");
            i17 = obj instanceof AppBrandStatObject ? ((AppBrandStatObject) obj).f82713f : 1000;
            Object obj2 = extras.get("key_appbrand_init_config");
            if (obj2 instanceof AppBrandInitConfigWC) {
                AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) obj2;
                str = appBrandInitConfigWC.f28810x;
                i19 = appBrandInitConfigWC.L;
            }
        }
        try {
            String string = jSONObject.getString("type");
            if (x8.K0(string)) {
                m2.e("MicroMsg.JsApiSecureTunnel", "securetunnel type nil", null);
                t8Var.a(i18, o("fail"));
                return;
            }
            String string2 = jSONObject.getString("reqbuf");
            if (x8.K0(string2)) {
                m2.e("MicroMsg.JsApiSecureTunnel", "securetunnel reqbuf nil", null);
                t8Var.a(i18, o("fail"));
                return;
            }
            String string3 = jSONObject.getString("cmd");
            ?? K0 = x8.K0(string3);
            if (K0 != 0) {
                m2.e("MicroMsg.JsApiSecureTunnel", "securetunnel cmd nil", null);
                t8Var.a(i18, o("fail"));
                return;
            }
            try {
            } catch (JSONException unused) {
                i18 = i16;
            }
            try {
                if (!string.equals("wxpay")) {
                    m2.j("MicroMsg.JsApiSecureTunnel", "secureTunnel callback fail: invalid type", null);
                    HashMap map = new HashMap();
                    map.put("err_desc", "invalid type");
                    t8Var.a(i16, r("fail", map));
                    return;
                }
                m2.j("MicroMsg.JsApiSecureTunnel", "secureTunnel doscene", null);
                com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
                lVar2.f66574a = new sl5();
                lVar2.f66575b = new tl5();
                lVar2.f66576c = "/cgi-bin/mmpay-bin/securetunnel";
                lVar2.f66588o = 2;
                lVar2.f66577d = 2632;
                if (jSONObject.has("timeout")) {
                    lVar2.f66582i = jSONObject.getInt("timeout");
                }
                lVar2.f66588o = 2;
                com.tencent.mm.modelbase.o oVarA = lVar2.a();
                sl5 sl5Var = (sl5) oVarA.f66620a.f66594a;
                sl5Var.f410006g = string2;
                sl5Var.f410003d = string3;
                sl5Var.f410005f = strE1;
                sl5Var.f410004e = appId;
                sl5Var.f410007h = i17;
                sl5Var.f410008i = 1;
                sl5Var.f410009m = str;
                sl5Var.f410010n = i19;
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new e0(this, d0Var));
            } catch (JSONException unused2) {
                i18 = i16;
                t8Var = K0;
                m2.e("MicroMsg.JsApiSecureTunnel", "mini app securetunnel parameter error", null);
                t8Var.a(i18, o("fail"));
            }
        } catch (JSONException unused3) {
        }
    }
}
