package kb1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;
import wq4.cs3;
import wq4.ds3;
import wq4.h27;
import wq4.j17;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.utils.c {

    /* renamed from: h */
    public static final HashMap f288051h = new HashMap();

    /* renamed from: g */
    public final AppBrandRuntime f288052g;

    public e(AppBrandRuntime appBrandRuntime, kotlin.jvm.internal.i iVar) {
        super(1);
        this.f288052g = appBrandRuntime;
        b bVar = new b(this);
        kotlin.jvm.internal.o.g(appBrandRuntime, "<this>");
        String str = appBrandRuntime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        bVar.invoke(kVar);
        appBrandRuntime.M.a(kVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c
    public void e(com.tencent.mm.plugin.appbrand.utils.a aVar, di5.a onEnd) {
        boolean zContains;
        com.tencent.mm.plugin.appbrand.networking.c0 c0VarA;
        c task = (c) aVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(onEnd, "onEnd");
        m2.j("MicroMsg.AppBrandJSApiUserAuthExecutor", "runTask " + task.f288045f, null);
        d dVar = new d(task.f288044e, onEnd);
        p pVar = t.f288088d;
        a0 a0Var = task.f288043d;
        if (!a0Var.f288037a.isRunning()) {
            dVar.onCancel();
            return;
        }
        com.tencent.mm.plugin.appbrand.y yVar = a0Var.f288037a;
        String appId = yVar.getAppId();
        p pVar2 = t.f288088d;
        String str = a0Var.f288038b;
        Set setB = pVar2.b(appId, false);
        if (setB != null) {
            synchronized (setB) {
                zContains = setB.contains(str);
            }
        } else {
            zContains = false;
        }
        if (zContains) {
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "requireUserAuth, before cgi, appId %s, api %s, found in AUTH_CACHE, return ok", appId, str);
            dVar.a();
            return;
        }
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "requestUSerAuth, before cgi, appId %s, api %s", appId, str);
        t tVar = new t(dVar, a0Var);
        String appId2 = yVar.getAppId();
        if (yVar.getRuntime() instanceof ge.n ? ((ge.n) yVar.getRuntime()).J1().f81123d : false) {
            c0VarA = la1.g.f296997m.a(yVar);
        } else {
            c0VarA = (com.tencent.mm.plugin.appbrand.networking.c0) yVar.B(com.tencent.mm.plugin.appbrand.networking.c0.class);
            Objects.requireNonNull(c0VarA);
        }
        AppBrandRuntime runtime = yVar.getRuntime();
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "checkAuth appId = %s,mApi = %s", appId2, str);
        cs3 cs3Var = new cs3();
        cs3Var.f396740d = appId2;
        cs3Var.f396744h = str;
        cs3Var.f396742f = tVar.f288091c;
        cs3Var.f396743g = new j17();
        cs3Var.f396746m = yVar.getRuntime().v0(str);
        String str2 = a0Var.f288039c;
        if (!ym5.l.e(ym5.l.u(str2))) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                h27 h27Var = new h27();
                cs3Var.f396745i = h27Var;
                h27Var.f400491d = jSONObject.optString("appId", null);
                ud.e eVar = (ud.e) runtime.T(ud.e.class, false);
                if (eVar != null) {
                    h27 h27Var2 = cs3Var.f396745i;
                    h27Var2.f400493f = eVar.a(h27Var2.f400491d);
                }
            } catch (Exception unused) {
            }
        }
        if (runtime instanceof ge.n) {
            cs3Var.f396743g.f402036e = ((ge.n) runtime).H1().f82713f;
        }
        if (yVar instanceof t8) {
            cs3Var.f396743g.f402037f = 1;
        } else if (yVar instanceof p5) {
            cs3Var.f396743g.f402037f = 2;
        }
        ((e65.q) c0VarA.z0("/cgi-bin/mmbiz-bin/js-authorize", appId2, cs3Var, ds3.class).u(new j(tVar, c0VarA, appId2)).b(new i(tVar))).p(new h(tVar, appId2, str));
    }
}
