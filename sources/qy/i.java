package qy;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.x5;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ox.q1;
import ox.x1;
import ux.d1;

/* loaded from: classes7.dex */
public final class i extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, jy.c callback) throws JSONException {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        if (((oc) ((b5) n0.c(b5.class))).ma()) {
            callback.b("current device has issue on transparent mode.");
            return;
        }
        m2.j("ECS_O.NativeHandler.MpActivityGiftPack", "launch mp lottery with params: " + jumpInfo.e().b().f181696a.length, null);
        String strC = oy0.d.c(jumpInfo.e().b().f181696a, 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity_info_base64", strC);
        if (context.f313047c != null) {
            String strAa = ((ux.d) ((q1) n0.c(q1.class))).aa(context.f313047c);
            m2.j("ECS_O.NativeHandler.MpActivityGiftPack", "set open event callback, eventId:" + strAa, null);
            jSONObject.put("ecsOpenEventId", strAa);
        }
        x1 x1Var = (x1) n0.c(x1.class);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        ((d1) x1Var).ma(string);
        callback.c();
    }
}
