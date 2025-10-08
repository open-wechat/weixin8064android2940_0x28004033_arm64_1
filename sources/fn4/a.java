package fn4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class a {
    public static final e a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        e eVar = new e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("cdnthumburl");
            o.f(strOptString, "optString(...)");
            eVar.y(strOptString);
            String strOptString2 = jSONObject.optString("cdnthumbmd5");
            o.f(strOptString2, "optString(...)");
            eVar.x(strOptString2);
            eVar.w(jSONObject.optInt("cdnthumblength", 0));
            eVar.z(jSONObject.optInt("cdnthumbwidth", 0));
            eVar.u(jSONObject.optInt("cdnthumbheight", 0));
            String strOptString3 = jSONObject.optString("cdnthumbaeskey");
            o.f(strOptString3, "optString(...)");
            eVar.t(strOptString3);
            return eVar;
        } catch (JSONException e16) {
            m2.e("MicroMsg.Common", e16.getMessage(), null);
            return null;
        }
    }
}
