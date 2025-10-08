package ts2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mh4.i2;
import org.json.JSONObject;
import sb0.a2;
import tb0.v0;

/* loaded from: classes.dex */
public class b {
    public b() {
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD = i2.d("aiSearchInnerInput");
        if (x8.K0(jSONObjectD.optString("hotword"))) {
            m2.e("MicroMsg.FTS.FTSAISearchInnerInputConfig", "get hotword failed", null);
            return;
        }
        jSONObjectD.optString("extParams", "");
        jSONObjectD.optString("navBarParams", "");
        jSONObjectD.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        jSONObjectD.optInt("businessType", 0);
    }
}
