package px1;

import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.yx5;

/* loaded from: classes14.dex */
public abstract class j {
    public static JSONObject a(yx5 yx5Var) throws JSONException {
        m2.s("HABBYGE-MALI.HellTimelineReport", "createInvalidateFeed, timeline: %s, %s, %s", Long.valueOf(yx5Var.f415602e), Long.valueOf(yx5Var.f415603f), Long.valueOf(yx5Var.f415604g));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("feedId", "10001");
            jSONObject.put("viewLikeCount", 0);
            jSONObject.put("viewCommentCount", 0);
            jSONObject.put("userName", "");
            jSONObject.put("feedheight", 0);
            jSONObject.put("realShowTime", new BigDecimal(yx5Var.f415602e).setScale(2, 4).doubleValue());
            jSONObject.put("stayTimeRelative", new BigDecimal(yx5Var.f415602e).setScale(2, 4).doubleValue());
            jSONObject.put("realScreenHeight", 0);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellTimelineReport", e16, "createInvalidateFeed-crash, %s", e16.getMessage());
        }
        return jSONObject;
    }
}
