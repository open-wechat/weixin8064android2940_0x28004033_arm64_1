package iv2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import hx.x1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class m0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String appId = jSONObject.optString("appId");
        String strOptString = jSONObject.optString("actId");
        if (x8.K0(appId) || x8.K0(strOptString)) {
            this.f134947f.a("appId or actId is null");
            return;
        }
        ((x1) bv4.n0.c(x1.class)).getClass();
        Context context = c();
        l0 l0Var = new l0(this);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        js1.l lVar2 = new js1.l();
        lVar2.f283861d = appId;
        lVar.f66574a = lVar2;
        lVar.f66575b = new js1.m();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getcloudgamedownloadinfo";
        lVar.f66577d = 4786;
        com.tencent.mm.ipcinvoker.wx_extension.h0.a(lVar.a(), new rs1.q(l0Var, context, strOptString, appId, 1));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
