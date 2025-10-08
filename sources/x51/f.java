package x51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.e0;
import ia1.g0;
import ia1.h0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 273;
    public static final String NAME = "operateUploadTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws IOException {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(l lVar, JSONObject jSONObject, int i16, c0 c0Var) throws IOException {
        ka1.e eVar = null;
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiOperateUploadTask", "data is null", null);
            return;
        }
        String strOptString = jSONObject.optString("uploadTaskId");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiOperateUploadTask", "uploadTaskId is null", null);
            lVar.a(i16, o("fail:uploadTaskId is null or nil"));
            return;
        }
        String strOptString2 = jSONObject.optString("operationType");
        if (x8.K0(strOptString2)) {
            m2.e("MicroMsg.JsApiOperateUploadTask", "operationType is null", null);
            lVar.a(i16, o("fail:operationType is null or nil"));
            return;
        }
        if (!strOptString2.equals("abort")) {
            lVar.a(i16, o("fail:unknown operationType"));
            return;
        }
        AtomicInteger atomicInteger = h0.f268750b;
        e0 e0VarA = g0.f268748a.a(lVar.getAppId());
        if (e0VarA == null) {
            m2.j("MicroMsg.JsApiOperateUploadTask", "upload is null", null);
            lVar.a(i16, o("fail:no task"));
            return;
        }
        if (strOptString != null) {
            synchronized (e0VarA.f268733g) {
                Iterator it = e0VarA.f268733g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ka1.e eVar2 = (ka1.e) it.next();
                    if (strOptString.equals(eVar2.f287935w)) {
                        eVar = eVar2;
                        break;
                    }
                }
            }
        }
        if (eVar == null) {
            m2.j("MicroMsg.JsApiOperateUploadTask", "uploadWorker is null %s", strOptString);
            lVar.a(i16, o("fail:no task"));
            return;
        }
        e0VarA.f268734h.add(eVar.f287935w);
        e0VarA.b(eVar.f287935w);
        eVar.a();
        lVar.a(i16, o("ok"));
        HashMap map = new HashMap();
        map.put("uploadTaskId", strOptString + "");
        map.put("state", "fail");
        map.put("errMsg", "abort");
        String string = new JSONObject(map).toString();
        b bVar = new b();
        bVar.p(lVar);
        bVar.r(string);
        bVar.n(c0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }
}
