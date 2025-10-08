package v61;

import android.text.TextUtils;
import c81.r1;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "setAcquireWebviewDom";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException, IOException {
        String[] strArr;
        c cVar;
        String str;
        String str2;
        r1 r1VarF2;
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            return;
        }
        oh5.g gVar = c.f379233f;
        if (jSONObject == null) {
            cVar = null;
        } else {
            boolean zOptBoolean = jSONObject.optBoolean("enableAcquireWebviewDom", false);
            if (zOptBoolean) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("type");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    ys4.c.d(jSONArrayOptJSONArray, new b(arrayList));
                    strArr = (String[]) arrayList.toArray(new String[0]);
                } else {
                    strArr = null;
                }
                if (strArr == null) {
                    strArr = new String[0];
                }
                cVar = new c(zOptBoolean, strArr);
            } else {
                cVar = (c) ((oh5.n) c.f379233f).getValue();
            }
        }
        if (cVar == null) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str2, jSONObject2));
            return;
        }
        k6 k6VarI0 = c0Var.I0();
        if (k6VarI0 != null) {
            k6VarI0.l1(cVar, true);
        }
        h7 h7VarL0 = c0Var.l0();
        if (h7VarL0 != null && (r1VarF2 = h7VarL0.f2()) != null) {
            r1VarF2.y(r1VarF2.f20765m);
        }
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i16, u(str2, jSONObject3));
    }
}
