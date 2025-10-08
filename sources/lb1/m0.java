package lb1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m0 {
    public m0(kotlin.jvm.internal.i iVar) {
    }

    public final PhoneItem a(String jsonStr) {
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            String strOptString = jSONObject.optString("mobile");
            String strOptString2 = jSONObject.optString("show_mobile");
            boolean zOptBoolean = jSONObject.optBoolean("need_auth", true);
            boolean zOptBoolean2 = jSONObject.optBoolean("allow_send_sms", true);
            String strOptString3 = jSONObject.optString("encryptedData");
            String strOptString4 = jSONObject.optString("iv");
            boolean zOptBoolean3 = jSONObject.optBoolean("is_wechat", false);
            boolean zOptBoolean4 = jSONObject.optBoolean("is_check", false);
            String strOptString5 = jSONObject.optString("cloud_id", "");
            String strOptString6 = jSONObject.optString("data", "");
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString2);
            kotlin.jvm.internal.o.d(strOptString3);
            kotlin.jvm.internal.o.d(strOptString4);
            kotlin.jvm.internal.o.d(strOptString5);
            kotlin.jvm.internal.o.d(strOptString6);
            return new PhoneItem(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, strOptString6);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneItem", "jsonStr:%s", jsonStr);
            return null;
        }
    }
}
