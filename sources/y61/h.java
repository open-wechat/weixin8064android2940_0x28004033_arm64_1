package y61;

import android.os.IInterface;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class h extends c {
    public static final int CTRL_INDEX = 896;
    public static final String NAME = "queryTrafficCardInfo";

    @Override // y61.c
    public void C(c0 c0Var, int i16, IInterface iInterface, JSONObject jSONObject) {
        String strI;
        if (jSONObject == null) {
            HashMap map = new HashMap();
            d dVar = d.f430175e;
            map.put("errCode", Integer.valueOf(dVar.f430197a));
            c0Var.a(i16, r("fail:" + dVar.f430198b, map));
            D(4, dVar.f430197a, "deviceData is null");
            m2.e("MicroMsg.JsApiQueryTrafficCardInfo", "deviceData is null, invoke fail: [%s] ! with appId[%s] callbackId[%s]", dVar.f430198b, c0Var.getAppId(), Integer.valueOf(i16));
            return;
        }
        String strOptString = jSONObject.optString("issuerID");
        int iOptInt = jSONObject.optInt("dataType");
        boolean z16 = iInterface instanceof ab.c;
        try {
            strI = z16 ? ((ab.a) ((ab.c) iInterface)).i(strOptString, iOptInt) : iInterface instanceof pt4.c ? ((pt4.a) ((pt4.c) iInterface)).i(strOptString, iOptInt) : "";
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiQueryTrafficCardInfo", "call huawei remote interface fail: [%s] ! ", e16.getMessage());
        }
        JSONObject jSONObject2 = !TextUtils.isEmpty(strI) ? new JSONObject(strI) : null;
        HashMap map2 = new HashMap();
        if (jSONObject2 == null) {
            d dVar2 = d.f430179i;
            map2.put("errCode", Integer.valueOf(dVar2.f430197a));
            c0Var.a(i16, r("fail:" + dVar2.f430198b, map2));
            D(4, dVar2.f430197a, "call remote interface exception");
            m2.e("MicroMsg.JsApiQueryTrafficCardInfo", "call remote interface exception.", null);
            return;
        }
        int iOptInt2 = jSONObject2.optInt("resultCode");
        d dVar3 = d.f430174d;
        int i17 = dVar3.f430197a;
        if (iOptInt2 == i17) {
            map2.put("errCode", Integer.valueOf(i17));
            map2.put("data", jSONObject2.optJSONObject("data"));
            c0Var.a(i16, r(dVar3.f430198b, map2));
            D(4, dVar3.f430197a, "");
            return;
        }
        d dVarA = z16 ? d.a(iOptInt2) : d.b(iOptInt2);
        if (dVarA == d.K) {
            dVarA = d.f430194x;
        }
        map2.put("errCode", Integer.valueOf(dVarA.f430197a));
        StringBuilder sb6 = new StringBuilder("fail:");
        String str = dVarA.f430198b;
        sb6.append(str);
        c0Var.a(i16, r(sb6.toString(), map2));
        D(4, dVarA.f430197a, str);
        m2.e("MicroMsg.JsApiQueryTrafficCardInfo", "Return code from huawei remote interface! with RetCode rechargeCard[%s] ", Integer.valueOf(iOptInt2));
    }
}
