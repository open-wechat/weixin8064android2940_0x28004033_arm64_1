package w51;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.q;
import ia1.r;
import ia1.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 243;
    public static final String NAME = "operateRequestTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws IOException {
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(l lVar, JSONObject jSONObject, int i16, c0 c0Var) throws IOException {
        r rVar = null;
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiOperateRequestTask", "data is null", null);
            return;
        }
        String strOptString = jSONObject.optString("requestTaskId");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiOperateRequestTask", "requestTaskId is null", null);
            lVar.a(i16, o("fail:requestTaskId is null or nil"));
            return;
        }
        String strOptString2 = jSONObject.optString("operationType");
        if (x8.K0(strOptString2)) {
            m2.e("MicroMsg.JsApiOperateRequestTask", "operationType is null", null);
            lVar.a(i16, o("fail:operationType is null or nil"));
            return;
        }
        if (!strOptString2.equals("abort")) {
            lVar.a(i16, o("fail:unknown operationType"));
            return;
        }
        q qVarA = s.f268854a.a(lVar);
        if (qVarA == null) {
            lVar.a(i16, o("fail:no task"));
            m2.s("MicroMsg.JsApiOperateRequestTask", "request is null", null);
            return;
        }
        if (strOptString != null) {
            synchronized (qVarA.f268809b) {
                Iterator it = qVarA.f268809b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    r rVar2 = (r) it.next();
                    if (strOptString.equals(rVar2.f268835j)) {
                        rVar = rVar2;
                        break;
                    }
                }
            }
        }
        boolean z16 = true;
        if (rVar != null) {
            m2.j("MicroMsg.AppBrandNetworkRequest", "lm:try to abortTask taskId:%s, appId:%s", rVar.f268835j, qVarA.f268816i);
            ((ConcurrentSkipListSet) qVarA.f268810c).add(rVar.f268835j);
            qVarA.f(rVar.f268835j, rVar.f268836k);
            if (!x8.K0(rVar.f268837l)) {
                CronetLogic.cancelCronetTask(rVar.f268837l);
            }
        } else if (((ConcurrentSkipListSet) qVarA.f268811d).contains(strOptString)) {
            ((ConcurrentSkipListSet) qVarA.f268810c).add(strOptString);
        } else {
            z16 = false;
        }
        if (!z16) {
            lVar.a(i16, o("fail:no task"));
            m2.s("MicroMsg.JsApiOperateRequestTask", "requestInfo is null requestTaskId:%s, appId:%s", strOptString, lVar.getAppId());
            return;
        }
        lVar.a(i16, o("ok"));
        HashMap map = new HashMap();
        map.put("requestTaskId", strOptString);
        map.put("state", "fail");
        map.put("errMsg", "abort");
        String string = new JSONObject(map).toString();
        c cVar = new c();
        cVar.p(lVar);
        cVar.r(string);
        cVar.n(c0Var);
        m2.j("MicroMsg.JsApiOperateRequestTask", "abortTask finish requestId:%s, appId:%s", strOptString, lVar.getAppId());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }
}
