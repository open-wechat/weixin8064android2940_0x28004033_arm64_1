package y61;

import android.os.IInterface;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class g extends c {
    public static final int CTRL_INDEX = 897;
    public static final String NAME = "issueTrafficCard";

    @Override // y61.c
    public void C(c0 c0Var, int i16, IInterface iInterface, JSONObject jSONObject) {
        String strG;
        if (jSONObject == null) {
            HashMap map = new HashMap();
            d dVar = d.f430175e;
            map.put("errCode", Integer.valueOf(dVar.f430197a));
            c0Var.a(i16, r("fail:" + dVar.f430198b, map));
            D(3, dVar.f430197a, "deviceData is null");
            m2.e("MicroMsg.JsApiIssueTrafficCard", "deviceData is null, invoke fail: [%s] ! with appId[%s] callbackId[%s]", dVar.f430198b, c0Var.getAppId(), Integer.valueOf(i16));
            return;
        }
        HashMap map2 = new HashMap();
        String strOptString = jSONObject.optString("issuerID");
        String strOptString2 = jSONObject.optString("orderNo");
        String strOptString3 = jSONObject.optString("cityCode");
        String strOptString4 = jSONObject.optString("orderStatus");
        map2.put("issuerID", strOptString);
        map2.put("orderNo", strOptString2);
        map2.put("appID", "APP-WECHAT");
        map2.put("operation", "1");
        map2.put("cityCode", strOptString3);
        map2.put("orderStatus", strOptString4);
        boolean z16 = iInterface instanceof ab.c;
        try {
            if (z16) {
                ((ab.a) ((ab.c) iInterface)).h(map2);
                strG = ((ab.a) ((ab.c) iInterface)).g(map2);
            } else if (iInterface instanceof pt4.c) {
                ((pt4.a) ((pt4.c) iInterface)).h(map2);
                strG = ((pt4.a) ((pt4.c) iInterface)).g(map2);
            } else {
                strG = "";
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiIssueTrafficCard", "call remote interface fail: [%s] ! ", e16.getMessage());
        }
        JSONObject jSONObject2 = !TextUtils.isEmpty(strG) ? new JSONObject(strG) : null;
        HashMap map3 = new HashMap();
        if (jSONObject2 == null) {
            d dVar2 = d.f430179i;
            map3.put("errCode", Integer.valueOf(dVar2.f430197a));
            c0Var.a(i16, r("fail:" + dVar2.f430198b, map3));
            D(3, dVar2.f430197a, "call remote interface exception");
            m2.e("MicroMsg.JsApiIssueTrafficCard", "call remote interface exception.", null);
            return;
        }
        int iOptInt = jSONObject2.optInt("resultCode");
        d dVar3 = d.f430174d;
        int i17 = dVar3.f430197a;
        if (iOptInt == i17) {
            map3.put("errCode", Integer.valueOf(i17));
            c0Var.a(i16, r(dVar3.f430198b, map3));
            D(3, dVar3.f430197a, "");
            return;
        }
        d dVarA = z16 ? d.a(iOptInt) : d.b(iOptInt);
        if (dVarA == d.K) {
            dVarA = d.D;
        }
        map3.put("errCode", Integer.valueOf(dVarA.f430197a));
        StringBuilder sb6 = new StringBuilder("fail:");
        String str = dVarA.f430198b;
        sb6.append(str);
        c0Var.a(i16, r(sb6.toString(), map3));
        D(3, dVarA.f430197a, str);
        m2.e("MicroMsg.JsApiIssueTrafficCard", "Return code from remote interface! with RetCode issueCard[%s] ", Integer.valueOf(iOptInt));
    }
}
