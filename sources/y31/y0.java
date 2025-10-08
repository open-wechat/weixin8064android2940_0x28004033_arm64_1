package y31;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.bb;
import wq4.cb;

/* loaded from: classes4.dex */
public class y0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 208;
    public static final String NAME = "requestAuthUserAutoFillData";

    /* renamed from: g, reason: collision with root package name */
    public k1 f429066g;

    public static void C(y0 y0Var, p5 p5Var, bb bbVar) {
        y0Var.getClass();
        ((com.tencent.mm.plugin.appbrand.networking.c0) p5Var.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/autofill/authinfo", p5Var.getAppId(), bbVar, cb.class).u(new x0(y0Var));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        p5 p5Var = (p5) lVar;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData data is invalid", null);
            p5Var.a(i16, o("fail:data is invalid"));
            return;
        }
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fields");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                linkedList.add(jSONArrayOptJSONArray.optString(i17));
            }
        }
        String strOptString = jSONObject.optString("wording");
        int iOptInt = jSONObject.optInt("authStatus", 2);
        int iOptInt2 = jSONObject.optInt("clientVersion", 0);
        String appId = p5Var.getAppId();
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData appId:%s, clientVersion:%s", appId, Integer.valueOf(iOptInt2));
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData wording:%s, authStatus:%d, fieldIds:%s", strOptString, Integer.valueOf(iOptInt), jSONArrayOptJSONArray);
        bb bbVar = new bb();
        bbVar.f395409e = linkedList;
        bbVar.f395408d = appId;
        bbVar.f395411g = iOptInt;
        bbVar.f395413i = iOptInt2;
        if (iOptInt2 == 1) {
            x3.h(new p0(this, p5Var, i16, bbVar, strOptString));
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("authGroupList");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                linkedList2.add("  " + jSONArrayOptJSONArray2.optString(i18));
            }
        }
        if (linkedList.size() == 0) {
            m2.e("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData fields is empty", null);
            p5Var.a(i16, o("fail:fields is empty"));
        } else if (TextUtils.isEmpty(strOptString)) {
            m2.e("MicroMsg.JsApiRequestAuthUserAutoFillData", "requestAuthUserAutoFillData wording is empty", null);
            p5Var.a(i16, o("fail:wording is empty"));
        } else {
            if (jSONObject.optJSONArray("authGroupList") != null) {
                m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "authGroupList:%s", jSONObject.optJSONArray("authGroupList").toString());
            }
            x3.h(new q0(this, p5Var, i16, bbVar, iOptInt, strOptString, linkedList2));
        }
    }
}
