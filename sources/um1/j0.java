package um1;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;
import wq4.vr;

/* loaded from: classes4.dex */
public abstract class j0 {
    public static vr a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        vr vrVar = new vr();
        vrVar.f412745d = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        vrVar.f412746e = jSONObject.optString("descriptor");
        vrVar.f412747f = jSONObject.optString("phone");
        vrVar.f412748g = jSONObject.optString("country");
        vrVar.f412749h = jSONObject.optString("province");
        vrVar.f412750i = jSONObject.optString("city");
        vrVar.f412751m = jSONObject.optString("address");
        vrVar.f412752n = (float) jSONObject.optDouble("distance");
        vrVar.f412753o = (float) jSONObject.optDouble("longitude");
        vrVar.f412754p = (float) jSONObject.optDouble("latitude");
        vrVar.f412755q = jSONObject.optString("jump_url");
        vrVar.f412756r = jSONObject.optString("app_brand_user_name");
        vrVar.f412757s = jSONObject.optString("app_brand_pass");
        return vrVar;
    }
}
