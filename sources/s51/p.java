package s51;

import com.tencent.luggage.sdk.jsapi.component.service.u0;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p extends n0 {
    public static final int CTRL_INDEX = 468;
    public static final String NAME = "onLoadSubPackageTaskStateChange";

    public static void x(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, String str2, String str3) {
        y(lVar, str, str2, str3, -1, -1L, -1L);
    }

    public static void y(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, String str2, String str3, int i16, long j16, long j17) {
        c0 c0Var = (c0) lVar;
        t tVar = (t) lVar.m(t.class);
        if (tVar == null) {
            tVar = new t(c0Var);
        }
        m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "the provided state:" + str2, null);
        if (!(str2.equals(oa.b.SUCCESS) || str2.equals("fail") || tVar.f351933d.contains(str2) || !tVar.f351934e)) {
            m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: formatEventCallback, but it has not been listened: taskId: %s, state: %s, progress: %d, currentWritten: %d, totalWritten: %d", str, str2, Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17));
            return;
        }
        m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "hy: formatEventCallback taskId: %s, state: %s, progress: %d, currentWritten: %d, totalWritten: %d", str, str2, Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17));
        HashMap map = new HashMap();
        map.put("taskId", str);
        map.put("state", str2);
        map.put("moduleName", str3);
        if (i16 >= 0) {
            map.put("progress", Integer.valueOf(i16));
        }
        if (j16 >= 0) {
            map.put("totalBytesWritten", Long.valueOf(j16));
        }
        if (j17 >= 0) {
            map.put("totalBytesExpectedToWrite", Long.valueOf(j17));
        }
        JSONObject jSONObject = new JSONObject(map);
        if (ym5.l.c(str2, oa.b.SUCCESS)) {
            u0.f29053b.a(lVar, str3, jSONObject);
        }
        p pVar = new p();
        pVar.u(lVar);
        pVar.r(jSONObject.toString());
        pVar.m();
    }
}
