package y61;

import android.os.IInterface;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class i extends c {
    public static final int CTRL_INDEX = 898;
    public static final String NAME = "rechargeTrafficCard";

    @Override // y61.c
    public void C(c0 c0Var, int i16, IInterface iInterface, JSONObject jSONObject) {
        String strJ;
        if (jSONObject == null) {
            HashMap map = new HashMap();
            d dVar = d.f430175e;
            map.put("errCode", Integer.valueOf(dVar.f430197a));
            c0Var.a(i16, r("fail:" + dVar.f430198b, map));
            D(5, dVar.f430197a, "deviceData is null");
            m2.e("MicroMsg.JsApiRechargeTrafficCard", "deviceData is null, invoke fail: [%s] ! with appId[%s] callbackId[%s]", dVar.f430198b, c0Var.getAppId(), Integer.valueOf(i16));
            return;
        }
        HashMap map2 = new HashMap();
        String strOptString = jSONObject.optString("issuerID");
        String strOptString2 = jSONObject.optString("orderNo");
        String strOptString3 = jSONObject.optString("cityCode");
        String strOptString4 = jSONObject.optString("retry");
        map2.put("issuerID", strOptString);
        map2.put("orderNo", strOptString2);
        map2.put("appID", "APP-WECHAT");
        map2.put("operation", "1");
        map2.put("cityCode", strOptString3);
        map2.put("retry", strOptString4);
        boolean z16 = iInterface instanceof ab.c;
        try {
            strJ = z16 ? ((ab.a) ((ab.c) iInterface)).j(map2) : iInterface instanceof pt4.c ? ((pt4.a) ((pt4.c) iInterface)).j(map2) : "";
            m2.j("MicroMsg.JsApiRechargeTrafficCard", "rechargeCardString: [%s]! params: [%s]", strJ, new JSONObject(map2).toString());
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiRechargeTrafficCard", "call remote interface fail: [%s] ! ", e16.getMessage());
        }
        JSONObject jSONObject2 = !TextUtils.isEmpty(strJ) ? new JSONObject(strJ) : null;
        HashMap map3 = new HashMap();
        if (jSONObject2 == null) {
            d dVar2 = d.f430179i;
            map3.put("errCode", Integer.valueOf(dVar2.f430197a));
            c0Var.a(i16, r("fail:" + dVar2.f430198b, map3));
            D(5, dVar2.f430197a, "call remote interface exception");
            m2.e("MicroMsg.JsApiRechargeTrafficCard", "call remote interface exception.", null);
            return;
        }
        int iOptInt = jSONObject2.optInt("resultCode");
        d dVar3 = d.f430174d;
        int i17 = dVar3.f430197a;
        if (iOptInt == i17) {
            map3.put("errCode", Integer.valueOf(i17));
            c0Var.a(i16, r(dVar3.f430198b, map3));
            D(5, dVar3.f430197a, "");
            return;
        }
        d dVarA = z16 ? d.a(iOptInt) : d.b(iOptInt);
        if (dVarA == d.K) {
            dVarA = d.F;
        }
        map3.put("errCode", Integer.valueOf(dVarA.f430197a));
        StringBuilder sb6 = new StringBuilder("fail:");
        String str = dVarA.f430198b;
        sb6.append(str);
        c0Var.a(i16, r(sb6.toString(), map3));
        D(5, dVarA.f430197a, str);
        m2.e("MicroMsg.JsApiRechargeTrafficCard", "Return code from remote interface! with RetCode rechargeCard[%s] ", Integer.valueOf(iOptInt));
    }
}
