package bn3;

import android.content.Context;
import b32.a1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gj4.y2;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.m9;

/* loaded from: classes.dex */
public final class h extends cn3.c {

    /* renamed from: e */
    public static final h f17131e = new h();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        gj4.g gVar = env.f247399d;
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.JsApiOpenFinderView", "openFinderView", null);
        String str = (String) msg.f247333a.get("extInfo");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("extInfo", new JSONObject(str));
            Context contextXg = ((w6) ((f5) n0.c(f5.class))).Xg();
            ((f5) n0.c(f5.class)).getClass();
            m9.d(a1.f11528a, contextXg, jSONObject.toString(), null, null, 12, null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiOpenFinderView", e16, "openFinderView exception", new Object[0]);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderView";
    }
}
