package e41;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x61.r0;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 178;
    private static final String NAME = "getBluetoothDevices";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        ArrayList arrayList;
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(166);
        String appId = lVar.getAppId();
        Object[] objArr = new Object[2];
        objArr[0] = appId;
        objArr[1] = jSONObject == null ? "" : jSONObject;
        m2.j("MicroMsg.JsApiGetBluetoothDevices", "appId:%s getBluetoothDevices data:%s", objArr);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVarB = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.b.b(appId);
        List listA = null;
        if (eVarB == null) {
            m2.e("MicroMsg.JsApiGetBluetoothDevices", "bleWorker is null, may not open ble", null);
            HashMap map = new HashMap();
            map.put("errCode", 10000);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1500101);
            lVar.a(i16, t("fail:not init", map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(r0.CTRL_INDEX, 170);
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.JsApiGetBluetoothDevices", "adapter is null or not enabled!", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 10001);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 1500102);
            lVar.a(i16, t("fail:not available", map2));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.b(r0.CTRL_INDEX, 172);
            return;
        }
        g41.c cVarI = eVarB.i();
        if (cVarI != null) {
            l41.i iVar = cVarI.f236003b;
            synchronized (iVar) {
                arrayList = iVar.f295656d == null ? new ArrayList() : new ArrayList(((HashMap) iVar.f295656d).values());
            }
        } else {
            arrayList = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null) {
            boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("useOldImpl", false) : false;
            m2.j("MicroMsg.JsApiGetBluetoothDevices", "useOldImpl: " + zOptBoolean, null);
            g41.c cVarI2 = eVarB.i();
            if (cVarI2 != null) {
                h41.i iVar2 = cVarI2.f236002a;
                listA = zOptBoolean ? iVar2.a() : iVar2.c(h41.h.f258896a);
            }
            arrayList.addAll(listA);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(((k41.f) it.next()).a());
                } catch (JSONException e16) {
                    m2.n("MicroMsg.JsApiGetBluetoothDevices", e16, "", new Object[0]);
                }
            }
        }
        try {
            jSONObject2.put("errMsg", k() + ":ok");
            jSONObject2.put("devices", jSONArray);
        } catch (JSONException e17) {
            m2.e("MicroMsg.JsApiGetBluetoothDevices", "put json value error : %s", Log.getStackTraceString(e17));
        }
        m2.j("MicroMsg.JsApiGetBluetoothDevices", "retJson %s", jSONObject2);
        lVar.a(i16, jSONObject2.toString());
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(TPPixelFormat.TP_PIX_FMT_MEDIACODEC);
    }
}
