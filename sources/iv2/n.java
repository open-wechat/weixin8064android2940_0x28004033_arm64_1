package iv2;

import com.tencent.mm.autogen.events.handleGameTabNavigationEvent;
import dl.j30;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.b1;

/* loaded from: classes6.dex */
public class n extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        handleGameTabNavigationEvent handlegametabnavigationevent = new handleGameTabNavigationEvent();
        j30 j30Var = handlegametabnavigationevent.f52350g;
        try {
            j30Var.f213243a = jSONObject.getString("eventName");
            j30Var.f213245c = ((com.tencent.mm.plugin.game.h0) ((b1) bv4.n0.c(b1.class))).da(c());
            j30Var.f213244b = jSONObject.toString();
            handlegametabnavigationevent.e();
        } catch (JSONException unused) {
            this.f134947f.a("Parse json fail");
        }
    }
}
