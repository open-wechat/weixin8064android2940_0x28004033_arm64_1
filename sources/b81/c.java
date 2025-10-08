package b81;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import sj1.y;
import vk1.m;
import wq4.km3;
import wq4.us3;

/* loaded from: classes6.dex */
public abstract class c extends f {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        Iterator<String> itKeys;
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            return;
        }
        if (jSONObject == null) {
            String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            String str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str2, jSONObject2));
            return;
        }
        TransferRequestInfo transferRequestInfo = new TransferRequestInfo();
        transferRequestInfo.f88494d = D();
        String strOptString = jSONObject.optString("scope");
        if (strOptString == null) {
            strOptString = "";
        }
        transferRequestInfo.f88496f = strOptString;
        transferRequestInfo.f88501n = jSONObject.optBoolean("needVerifySignature", false);
        transferRequestInfo.f88499i = jSONObject.optBoolean("is_security_check", false);
        transferRequestInfo.f88502o = c0Var.getAppId();
        transferRequestInfo.f88495e = "";
        us3 us3Var = new us3();
        String strOptString2 = jSONObject.optString("reqUrl");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        us3Var.f411925d = strOptString2;
        String strOptString3 = jSONObject.optString("reqBody");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        us3Var.f411926e = strOptString3;
        us3Var.f411927f = jSONObject.optInt("cgiCmdId", 0);
        us3Var.f411929h = jSONObject.optInt(oa.b.METHOD, 0);
        transferRequestInfo.f88498h = us3Var;
        String strOptString4 = jSONObject.optString("debug_env", "");
        o.d(strOptString4);
        transferRequestInfo.f88505r = strOptString4.length() > 0 ? ((m) ((y) j1.s(y.class))).b(strOptString4) : "";
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("debug_cookies");
        if (jSONObjectOptJSONObject != null) {
            transferRequestInfo.f88506s = jSONObjectOptJSONObject.optString("route_tag", "");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString5 = jSONObjectOptJSONObject2.optString(next);
                if (strOptString5 == null) {
                    strOptString5 = "";
                }
                LinkedList linkedList = transferRequestInfo.f88498h.f411928g;
                km3 km3Var = new km3();
                km3Var.f403255d = next;
                km3Var.f403256e = strOptString5;
                linkedList.push(km3Var);
            }
        }
        ((m) ((y) j1.s(y.class))).c(transferRequestInfo, new b(this, i16, c0Var));
    }

    public abstract String C();

    public abstract int D();
}
