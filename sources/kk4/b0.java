package kk4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class b0 {
    public static Map a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int iO = x8.O(next, -1);
            if (iO == -1) {
                m2.j("MicroMsg.GameWebReportUtil", "reportData key error", null);
            } else {
                map.put(Integer.valueOf(iO), jSONObject.opt(next));
            }
        }
        return map;
    }

    public static void b(String str, Map map) {
        if (t3.a() || a3.v()) {
            Map map2 = y.f291109a;
            if (x8.K0(str)) {
                return;
            }
            HashMap map3 = (HashMap) y.f291109a;
            Map map4 = (Map) map3.get(str);
            if (map4 != null) {
                map4.putAll(map);
                return;
            } else {
                map3.put(str, new HashMap(map));
                return;
            }
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Integer num : map.keySet()) {
                    jSONObject.put(String.valueOf(num), map.get(num));
                }
            } catch (Exception unused) {
            }
        }
        bundle.putString("report_data", jSONObject.toString());
        bundle.putString("page_key", str);
        ((z30.k) ((com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class))).getClass();
        ToolsProcessIPCService.a(bundle, a0.class, null);
    }
}
