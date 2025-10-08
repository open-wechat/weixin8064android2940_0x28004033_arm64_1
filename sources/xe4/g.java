package xe4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: a */
    public String f422890a;

    /* renamed from: b */
    public String f422891b;

    /* renamed from: c */
    public String f422892c;

    /* renamed from: d */
    public String f422893d;

    public g(String str, String str2, String str3, String str4) {
        this.f422890a = str;
        this.f422891b = str2;
        this.f422892c = str3;
        this.f422893d = str4;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f422890a);
            jSONObject.put("desc", this.f422891b);
            jSONObject.put("iconurl", this.f422892c);
            jSONObject.put("iconmd5", this.f422893d);
        } catch (JSONException e16) {
            m2.e("MicroMsg.NetSceneGetHbRefundConfig", "HbRefundTimeParcelable getJSONObjectString() Exception: %s", e16.getMessage());
        }
        return jSONObject;
    }

    public String toString() {
        return "HbRefundTimeParcelable{title='" + this.f422890a + "', desc='" + this.f422891b + "', iconurl='" + this.f422892c + "', iconmd5='" + this.f422893d + "'}";
    }
}
