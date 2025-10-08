package com.tencent.mm.plugin.datareport.cgi;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import iw1.e0;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a */
    public final HashMap f91271a;

    public b() throws JSONException {
        this.f91271a = null;
        this.f91271a = new HashMap();
        a(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
    }

    public void a(String str) throws JSONException {
        HashMap map = this.f91271a;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_data_report_sdk_cgi_config, "", true);
        if (x8.K0(strFa)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strFa);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                if (jSONObject != null) {
                    a aVar = new a(jSONObject.optInt("businessId"), jSONObject.optInt("cmdId"), jSONObject.optString("cgiPath"), jSONObject.optInt("tryCount"));
                    int i17 = aVar.f91267a;
                    if (i17 > 0) {
                        map.put(Integer.valueOf(i17), aVar);
                    }
                    m2.j("MicroMsg.SDKCGIReport.CliReportCgiRouter", "reset Expt config cgi Router info [%s]", aVar);
                }
            }
        } catch (JSONException | Exception unused) {
        }
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(map != null ? map.size() : 0);
        objArr[2] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
        m2.j("MicroMsg.SDKCGIReport.CliReportCgiRouter", "resetExptConfig [%s] routeMap[%d] cost[%d]", objArr);
    }
}
