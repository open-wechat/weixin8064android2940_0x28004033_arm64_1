package iv2;

import com.tencent.mm.autogen.events.OpenGameCenterEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.sn;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class x extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("invalid_params");
            return;
        }
        m2.j("LiteAppJsApiOpenGameCenter", "JsonData = %s", jSONObject.toString());
        OpenGameCenterEvent openGameCenterEvent = new OpenGameCenterEvent();
        sn snVar = openGameCenterEvent.f51945g;
        snVar.f214104a = jSONObject;
        snVar.f214105b = a3.f181960a;
        openGameCenterEvent.e();
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
