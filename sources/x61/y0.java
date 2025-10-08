package x61;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class y0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1225;
    private static final String NAME = "systemCapabilityAuthorizationStatus";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        m2.j("JsApiSystemCapabilityAuthorizationStatus", "invoke: " + jSONObject, null);
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("capability", -1)) : null;
        Integer numValueOf2 = jSONObject != null ? Integer.valueOf(jSONObject.optInt("authScene", -1)) : null;
        yt4.h0 h0Var = (numValueOf != null && numValueOf.intValue() == 1) ? yt4.h0.LOCAION : (numValueOf != null && numValueOf.intValue() == 6) ? yt4.h0.STORAGE : (numValueOf != null && numValueOf.intValue() == 11) ? yt4.h0.CAMERA : null;
        if (h0Var == null) {
            m2.e("JsApiSystemCapabilityAuthorizationStatus", "capability error: " + numValueOf, null);
            if (yVar != null) {
                str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                str2 = str != null ? str : "";
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 101);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                yVar.a(i16, u(str2, jSONObject2));
                return;
            }
            return;
        }
        yt4.g0 g0Var = (numValueOf2 != null && numValueOf2.intValue() == 14) ? yt4.g0.f439611v : (numValueOf2 != null && numValueOf2.intValue() == 42) ? yt4.g0.M : (numValueOf2 != null && numValueOf2.intValue() == 46) ? yt4.g0.N : null;
        if (g0Var == null) {
            m2.e("JsApiSystemCapabilityAuthorizationStatus", "authScene error: " + numValueOf2, null);
            if (yVar != null) {
                str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                str2 = str != null ? str : "";
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 101);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                yVar.a(i16, u(str2, jSONObject3));
                return;
            }
            return;
        }
        Context f139119d = yVar != null ? yVar.getF139119d() : null;
        if (f139119d == null) {
            kotlin.jvm.internal.o.d(yVar);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            yVar.a(i16, u(str2, jSONObject4));
            return;
        }
        Set setEntrySet = zt4.i.f447425b.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Map.Entry) next).getValue() == h0Var) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add((String) ((Map.Entry) it5.next()).getKey());
        }
        Iterator it6 = arrayList2.iterator();
        int i17 = -1;
        while (it6.hasNext()) {
            yt4.i0 i0VarPa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).Pa(f139119d, (String) it6.next(), g0Var.f439617e);
            if (i0VarPa == yt4.i0.SYSTEM_REFUSE) {
                i17 = 2;
            } else {
                if (i0VarPa == yt4.i0.BUSINESS_REFUSE) {
                    i17 = 3;
                }
                if (i0VarPa == yt4.i0.GRANTED && i17 != 3) {
                    i17 = 1;
                }
                if (i0VarPa == yt4.i0.ERROR) {
                    m2.e("JsApiSystemCapabilityAuthorizationStatus", "IPluginSensitive.PERMISSION_RESULT.ERROR = " + i0VarPa.f439641d, null);
                }
            }
        }
        Map mapJ = ph5.c1.j(new oh5.l("retCode", 0), new oh5.l("status", Integer.valueOf(i17)));
        m2.j("JsApiSystemCapabilityAuthorizationStatus", "invoke: result " + mapJ, null);
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!(mapJ instanceof HashMap)) {
            mapJ = new HashMap(mapJ);
        }
        mapJ.put("errno", 0);
        yVar.a(i16, t("ok", mapJ));
    }
}
