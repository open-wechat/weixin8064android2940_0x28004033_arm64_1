package sb0;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes.dex */
public class a2 extends bv4.w implements tb0.v0 {
    public boolean aa(int i16, int i17) {
        JSONArray jSONArrayOptJSONArray = mh4.i2.d("hideEnterKeyboard").optJSONArray("items");
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
            if (jSONObjectOptJSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) == i16 && jSONObjectOptJSONObject.optInt("type", 0) == i17) {
                return true;
            }
        }
        return false;
    }
}
