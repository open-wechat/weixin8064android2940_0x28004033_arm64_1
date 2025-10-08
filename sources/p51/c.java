package p51;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l0;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import m13.i;
import m13.j;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c extends l0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.l0
    public boolean a(Activity activity, JSONObject jSONObject, int i16) {
        ?? r112;
        String strOptString = jSONObject.optString("defaultWishingWord", null);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scope");
        if (jSONArrayOptJSONArray != null) {
            boolean zContains = jSONArrayOptJSONArray.toString().contains("friend");
            boolean zContains2 = jSONArrayOptJSONArray.toString().contains("public");
            r112 = zContains2;
            r112 = zContains2;
            if (zContains2 && zContains) {
                r112 = 2;
            }
        } else {
            m2.j("MicroMsg.JsApiSendRedPacket", "launch scope is nil", null);
            r112 = 0;
        }
        i iVar = (i) n0.c(i.class);
        String appId = this.f76760a.getAppId();
        ((j) iVar).getClass();
        Intent intentPutExtra = new Intent(activity, (Class<?>) WxaLuckyMoneyPrepareUI.class).putExtra("appId", appId).putExtra("defaultWishingWord", strOptString).putExtra("range", r112);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/IWxaLuckyMoneyImpl", "launchPrepareLuckyMoney", "(Landroid/app/Activity;Ljava/lang/String;ILjava/lang/String;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l0
    public void b(int i16, String str) {
        m2.j("MicroMsg.JsApiSendRedPacket", "onError errCode: %d,errMsg: %s", Integer.valueOf(i16), str);
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        this.f76760a.a(this.f76762c, this.f76763d.r(str, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l0
    public void c(int i16, Intent intent) {
        m2.j("MicroMsg.JsApiSendRedPacket", "PrepareLuckyMoneyRequest.onResult ", null);
        if (intent == null || intent.getStringExtra("sendId") == null) {
            m2.e("MicroMsg.JsApiSendRedPacket", "onResult data = [%s]", intent);
            b(-1, "fail:system error {{result data error or sendId is null}}");
            return;
        }
        String stringExtra = intent.getStringExtra("sendId");
        m2.j("MicroMsg.JsApiSendRedPacket", "PrepareLuckyMoneyRequest.onResult sendId = %s,share = %b", stringExtra, Boolean.valueOf(intent.getBooleanExtra("result_share_msg", false)));
        m2.j("MicroMsg.JsApiSendRedPacket", "GetLuckMoneyRequest.onResult", null);
        HashMap map = new HashMap();
        map.put("errCode", 0);
        map.put("redPacketId", stringExtra);
        this.f76760a.a(this.f76762c, this.f76763d.r("ok", map));
    }
}
