package x61;

import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.vb;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = 425;
    public static final String NAME = "getBatteryInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        ad1.e eVarA;
        String str;
        String str2;
        m2.j("MicroMsg.JsApiGetBatteryInfo", "JsApiGetBatteryInfo: start", null);
        if (lVar == null) {
            m2.e("MicroMsg.JsApiGetBatteryInfo", "JsApiGetBatteryInfo no component", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            return u(str2, jSONObject2);
        }
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.e("MicroMsg.JsApiGetBatteryInfo", "JsApiGetBatteryInfo no context", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            return u(str2, jSONObject3);
        }
        BatteryManager batteryManager = (BatteryManager) f139119d.getSystemService("batterymanager");
        if (batteryManager == null) {
            m2.e("MicroMsg.JsApiGetBatteryInfo", "JsApiGetBatteryInfo no batteryManager", null);
            batteryManager = null;
        } else {
            m2.j("MicroMsg.JsApiGetBatteryInfo", "JsApiGetBatteryInfo: BatteryManager got!", null);
        }
        if (batteryManager == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            return u(str2, jSONObject4);
        }
        int intProperty = batteryManager.getIntProperty(4);
        boolean zIsCharging = batteryManager.isCharging();
        m2.j("MicroMsg.JsApiGetBatteryInfo", "BatteryInfo Api23 level = %d, isCharging = %b", Integer.valueOf(intProperty), Boolean.valueOf(zIsCharging));
        ad1.d dVar = (ad1.d) ad1.a.INST.f2512d;
        synchronized (dVar) {
            Context context = dVar.f2515d;
            if (context == null) {
                m2.e("MicroMsg.AppBrandBatteryManagerImplBelow21", "getBatteryInfo no context", null);
                eVarA = ad1.a.f2510g;
            } else {
                Intent intentRegisterReceiver = dVar.f2518g;
                if (intentRegisterReceiver == null) {
                    dVar.f2520i = new ad1.c(dVar, null);
                    intentRegisterReceiver = context.getApplicationContext().registerReceiver(dVar.f2520i, dVar.f2516e);
                    dVar.f2518g = intentRegisterReceiver;
                }
                if (intentRegisterReceiver == null) {
                    m2.e("MicroMsg.AppBrandBatteryManagerImplBelow21", "getBatteryInfo no intent got", null);
                    eVarA = ad1.a.f2510g;
                } else {
                    eVarA = dVar.f2517f.a(intentRegisterReceiver);
                }
            }
        }
        m2.j("MicroMsg.JsApiGetBatteryInfo", "BatterInfo Below21, level = %d, isCharging = %b", Integer.valueOf(eVarA.f2522b), Boolean.valueOf(eVarA.f2521a));
        boolean zIsOnPowerSavedMode = ((vb) bv4.n0.c(vb.class)).isOnPowerSavedMode();
        m2.j("MicroMsg.JsApiGetBatteryInfo", "isLowPowerModeEnabled:%b", Boolean.valueOf(zIsOnPowerSavedMode));
        HashMap map = new HashMap();
        if (intProperty < 0) {
            intProperty = eVarA.f2522b;
        }
        map.put(oa.b.LEVEL, Integer.valueOf(intProperty));
        map.put("isCharging", Boolean.valueOf(zIsCharging || eVarA.f2521a));
        map.put("isLowPowerModeEnabled", Boolean.valueOf(zIsOnPowerSavedMode));
        return r("ok", map);
    }
}
