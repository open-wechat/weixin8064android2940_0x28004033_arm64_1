package p51;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l0;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import m13.i;
import m13.j;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends l0 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.l0
    public boolean a(Activity activity, JSONObject jSONObject, int i16) {
        String appId = this.f76760a.getAppId();
        String strOptString = jSONObject.optString("redPacketId", null);
        if (x8.K0(appId) || x8.K0(strOptString)) {
            m2.j("MicroMsg.JsApiOpenRedPacket", "GetLuckMoneyRequest.launch appId = [%s] sendId = [%s]", appId, strOptString);
            return false;
        }
        ((j) ((i) n0.c(i.class))).getClass();
        Intent intentPutExtra = new Intent(activity, (Class<?>) WxaLuckyMoneyReceiveUI.class).putExtra("appId", appId).putExtra("sendId", strOptString);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/IWxaLuckyMoneyImpl", "launchReceiveLuckyMoney", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l0
    public void b(int i16, String str) {
        m2.j("MicroMsg.JsApiOpenRedPacket", "onError errCode: %d,errMsg: %s", Integer.valueOf(i16), str);
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        this.f76760a.a(this.f76762c, this.f76763d.r(str, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l0
    public void c(int i16, Intent intent) {
        m2.j("MicroMsg.JsApiOpenRedPacket", "GetLuckMoneyRequest.onResult", null);
        HashMap map = new HashMap();
        map.put("errCode", 0);
        this.f76760a.a(this.f76762c, this.f76763d.r("ok", map));
    }
}
