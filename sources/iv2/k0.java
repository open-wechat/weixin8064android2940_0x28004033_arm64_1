package iv2;

import com.tencent.mm.autogen.events.handleGameTabNavigationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.j30;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.b1;

/* loaded from: classes6.dex */
public class k0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            m2.e("MicroMsg.LiteAppJsApiSetGameTab", "data is null", null);
            this.f134947f.a("null_data");
            return;
        }
        handleGameTabNavigationEvent handlegametabnavigationevent = new handleGameTabNavigationEvent();
        String strDa = ((com.tencent.mm.plugin.game.h0) ((b1) bv4.n0.c(b1.class))).da(c());
        j30 j30Var = handlegametabnavigationevent.f52350g;
        j30Var.f213245c = strDa;
        j30Var.f213243a = this.f335422d;
        j30Var.f213244b = jSONObject.toString();
        handlegametabnavigationevent.e();
    }
}
