package m94;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wa0.h0;
import xa0.g0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/l;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class l extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiOpenK1KWebView", "openK1kWebView: " + jSONObject, null);
        if (jSONObject != null) {
            try {
                if (jSONObject.optInt("actionType") == 6) {
                    ((h0) ((g0) n0.c(g0.class))).ga(jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 53), jSONObject.optInt("subScene", 5), c());
                } else {
                    ((h0) ((g0) n0.c(g0.class))).ya(c(), jSONObject.toString());
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.LiteAppJsApiOpenK1KWebView", "openK1kWebView failed: " + e16, null);
                this.f134947f.a("fail");
                return;
            }
        }
        this.f134947f.b();
    }
}
