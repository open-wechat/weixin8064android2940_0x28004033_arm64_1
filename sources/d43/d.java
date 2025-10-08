package d43;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f208106a;

    public d(String str) {
        this.f208106a = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("eu_protocol_url");
            jSONObject.optInt("0");
            this.f208106a = jSONObject.optString("wxpay_protocol_url");
        } catch (Exception e16) {
            m2.n("MciroMsg.EUInfo", e16, "", new Object[0]);
        }
    }
}
