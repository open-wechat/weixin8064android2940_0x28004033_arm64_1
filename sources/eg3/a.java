package eg3;

import android.content.Context;
import android.content.Intent;
import bu0.z;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import mh4.l2;
import oq4.l;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.e3;
import tb0.u0;
import vj.o;
import wq4.yk;

/* loaded from: classes9.dex */
public abstract class a {
    public static void a(yk ykVar, Context context, String str) {
        if (x8.K0(ykVar.f415288h)) {
            return;
        }
        String str2 = ykVar.f415288h;
        m2.j("MicroMsg.NewBizInfoUtil", "jumpToSearch username: %s, suggestData: %s", str, str2);
        ((e3) ((u0) n0.c(u0.class))).getClass();
        Intent intentA = l2.a();
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("ftsbizscene", 76);
        intentA.putExtra("ftsType", 2);
        ((e3) ((u0) n0.c(u0.class))).getClass();
        Map mapB = l2.b(76, false, 2);
        HashMap map = (HashMap) mapB;
        map.put("userName", str);
        if (!x8.K0(str2)) {
            map.put("thirdExtParam", str2);
        }
        intentA.putExtra("rawUrl", l2.e(mapB, 0));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsbizusername", str);
        intentA.addFlags(67108864);
        l.z(context, intentA, null);
    }

    public static void b(yk ykVar, Context context, String str, int i16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", ykVar.f415288h);
        intent.putExtra("geta8key_username", str);
        intent.putExtra("msgUsername", str);
        intent.putExtra("geta8key_scene", i16);
        intent.putExtra("key_enable_teen_mode_check", true);
        intent.putExtra("key_enable_fts_quick", true);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static void c(yk ykVar, Context context, String str) {
        if (x8.K0(ykVar.f415288h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(ykVar.f415288h);
            o oVarB = z.b(str);
            String str2 = ykVar.f415287g;
            String str3 = String.format("%s:%s:%s:%s", str, Integer.valueOf(!x8.K0(str2) ? str2.length() - str2.replace("_", "").length() : 0), ykVar.f415286f, jSONObject.optString("pagePath"));
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82713f = 1102;
            appBrandStatObject.f82714g = str3;
            ((oc) ((b5) n0.c(b5.class))).Ba(context, jSONObject.optString("userName"), null, 0, 0, jSONObject.optString("pagePath"), appBrandStatObject, oVarB == null ? null : oVarB.field_appId);
        } catch (JSONException e16) {
            m2.e("MicroMsg.NewBizInfoUtil", e16.getMessage(), null);
        }
    }
}
