package iv2;

import android.content.Intent;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.nl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (!jSONObject.has("url")) {
            this.f134947f.a("url is null");
            return;
        }
        try {
            NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent = new NotifyGameWebviewOperationEvent();
            nl nlVar = notifyGameWebviewOperationEvent.f51888g;
            nlVar.f213676a = 2;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", jSONObject.getString("url"));
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            intent.putExtra("nextAnimIn", s03.w.a(jSONObject));
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            intent.putExtra("currentAnimOut", s03.w.b(jSONObject));
            nlVar.f213677b = c();
            if (jSONObject.has(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO)) {
                intent.putExtra("game_liteapp_pass_data", jSONObject.getJSONObject(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO).toString());
            }
            intent.putExtra("shouldCheckLimitedMode", Boolean.valueOf(jSONObject.optBoolean("shouldCheckLimitedMode", true)));
            nlVar.f213678c = intent;
            notifyGameWebviewOperationEvent.e();
            this.f134947f.b();
        } catch (JSONException e16) {
            m2.n("LiteAppJsApiStartGameWebview", e16, "get url", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
