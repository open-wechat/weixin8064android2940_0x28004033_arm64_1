package y31;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import lb1.j2;
import lb1.l2;
import org.json.JSONObject;
import wq4.o6;

/* loaded from: classes8.dex */
public class j0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 209;
    private static final String NAME = "getPhoneNumber";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data, int i16) {
        p5 env = (p5) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        if (env.getContext() == null || !(env.getContext() instanceof Activity)) {
            m2.e("MicroMsg.JsApiGetPhoneNumberNew", "env is null, return", null);
            env.a(i16, o("fail"));
            return;
        }
        m2.j("MicroMsg.JsApiGetPhoneNumberNew", "getPhoneNumber data:%s", data.toString());
        env.getContext();
        l2 l2Var = l2.f297218a;
        String appId = env.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        synchronized (l2Var) {
            l2.f297219b.put(appId, new j2(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, 268435455, null));
        }
        String strOptString = data.optString("api_name", "webapi_getuserwxphone");
        boolean zOptBoolean = data.optBoolean("with_credentials", true);
        wd1.g1 g1Var = new wd1.g1(env.getContext());
        e65.q qVar = (e65.q) ((e65.q) e65.u.d()).u(new k(this, g1Var, env)).i(new l(this)).i(new m(this, env, strOptString, zOptBoolean)).i(new n(this, env, strOptString, zOptBoolean)).i(o.f429009a).s(new q(env, this, g1Var)).a(f65.d.f226143b, new r(env, i16, this));
        qVar.p(new s(env, i16, this));
        qVar.q(f65.d.f226142a, new t(env, g1Var));
    }

    public boolean C(p5 env, i iVar) {
        o6 o6Var;
        kotlin.jvm.internal.o.g(env, "env");
        return (iVar == null || (o6Var = iVar.f428983b) == null || !o6Var.f406321d) ? false : true;
    }
}
