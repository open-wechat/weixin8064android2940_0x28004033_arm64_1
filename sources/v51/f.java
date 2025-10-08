package v51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.h;
import ia1.i;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 270;
    public static final String NAME = "operateDownloadTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws IOException {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(l lVar, JSONObject jSONObject, int i16, c0 c0Var) throws IOException {
        ja1.f fVar = null;
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiOperateDownloadTask", "data is null", null);
            return;
        }
        String strOptString = jSONObject.optString("downloadTaskId");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiOperateDownloadTask", "downloadTaskId is null", null);
            lVar.a(i16, o("fail:downloadTaskId is null or nil"));
            return;
        }
        String strOptString2 = jSONObject.optString("operationType");
        if (x8.K0(strOptString2)) {
            m2.e("MicroMsg.JsApiOperateDownloadTask", "operationType is null", null);
            lVar.a(i16, o("fail:operationType is null or nil"));
            return;
        }
        if (!strOptString2.equals("abort")) {
            lVar.a(i16, o("fail:unknown operationType"));
            return;
        }
        AtomicInteger atomicInteger = i.f268752b;
        ia1.f fVarA = h.f268749a.a(lVar.getAppId());
        if (fVarA == null) {
            lVar.a(i16, o("fail:no task"));
            m2.s("MicroMsg.JsApiOperateDownloadTask", "download is null", null);
            return;
        }
        if (strOptString != null) {
            synchronized (fVarA.f268747j) {
                Iterator it = fVarA.f268747j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ja1.f fVar2 = (ja1.f) it.next();
                    if (strOptString.equals(fVar2.f278808v)) {
                        fVar = fVar2;
                        break;
                    }
                }
            }
        }
        if (fVar == null) {
            lVar.a(i16, o("fail:no task"));
            m2.s("MicroMsg.JsApiOperateDownloadTask", "downloadWorker is null %s", strOptString);
            return;
        }
        fVarA.f268744g.add(fVar.f278808v);
        fVarA.a(fVar.f278808v);
        fVar.a();
        lVar.a(i16, o("ok"));
        HashMap map = new HashMap();
        map.put("downloadTaskId", strOptString + "");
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
