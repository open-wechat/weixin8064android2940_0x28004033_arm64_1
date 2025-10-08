package kb1;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ib1.d1;
import java.util.HashMap;
import wq4.as3;
import wq4.bs3;
import wq4.ds3;
import wq4.fr3;
import wq4.vi5;

/* loaded from: classes8.dex */
public class t {

    /* renamed from: d */
    public static final p f288088d = new p(null);

    /* renamed from: a */
    public final r f288089a;

    /* renamed from: b */
    public final a0 f288090b;

    /* renamed from: c */
    public final int f288091c;

    public t(r rVar, a0 a0Var) {
        this.f288089a = new f(this, rVar, a0Var);
        this.f288090b = a0Var;
        this.f288091c = a0Var.f288037a.getRuntime().f70472o.f72851g;
    }

    public static void a(t tVar, com.tencent.mm.plugin.appbrand.networking.c0 c0Var, ds3 ds3Var) {
        a0 a0Var = tVar.f288090b;
        com.tencent.mm.plugin.appbrand.y yVar = a0Var.f288037a;
        String appId = yVar.getAppId();
        String str = a0Var.f288038b;
        AppBrandRuntime runtime = yVar.getRuntime();
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "requireUserAuth, appId %s, api %s, checkAuth Response.errcode %d", appId, str, Integer.valueOf(ds3Var.f397597d.f399330d));
        fr3 fr3Var = ds3Var.f397597d;
        int i16 = fr3Var.f399330d;
        r rVar = tVar.f288089a;
        if (i16 == 0) {
            f288088d.d(appId, str);
            ((f) rVar).a();
            return;
        }
        if (i16 != -12000) {
            int i17 = fr3Var.f399332f;
            if (i17 == 0) {
                rVar.b(fr3Var.f399331e);
                return;
            } else {
                ((f) rVar).c(i17, fr3Var.f399331e);
                return;
            }
        }
        vi5 vi5Var = (vi5) ds3Var.f397598e.get(0);
        if (vi5Var == null) {
            rVar.b(null);
            return;
        }
        if ((runtime instanceof ge.n) && ((ge.n) runtime).w1()) {
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "requireUserAuth, is headless mode", null);
            ((f) rVar).onCancel();
            return;
        }
        String str2 = ds3Var.f397603m;
        String str3 = ds3Var.f397602i;
        String str4 = ds3Var.f397601h;
        String str5 = vi5Var.f412557d;
        boolean zB = d1.b(str5, runtime.i0());
        String strA = d1.a(str5, runtime);
        if (!zB || !TextUtils.isEmpty(strA)) {
            yVar.p(new o(tVar, runtime, yVar, str5, ds3Var, appId, str, c0Var, str2, vi5Var, str4, str3, zB, strA));
        } else {
            rVar.b("fail:require permission desc");
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "requestUserAuth, user confirm, error = fail:require permission desc", null);
        }
    }

    public static void b(t tVar, com.tencent.mm.plugin.appbrand.networking.c0 c0Var, String str, int i16, boolean z16, boolean z17, s sVar) {
        tVar.getClass();
        as3 as3Var = new as3();
        a0 a0Var = tVar.f288090b;
        as3Var.f395078d = a0Var.f288037a.getAppId();
        as3Var.f395079e.add(str);
        as3Var.f395080f = i16;
        as3Var.f395083i = z17;
        String appId = a0Var.f288037a.getAppId();
        c0Var.z0("/cgi-bin/mmbiz-bin/js-authorize-confirm", appId, as3Var, bs3.class).u(new g(tVar, i16, appId, a0Var.f288038b, str, z16, sVar));
    }

    public static void c(a0 a0Var, r rVar) {
        e eVar;
        if (x8.K0(a0Var.f288037a.getAppId()) || x8.K0(a0Var.f288038b)) {
            return;
        }
        com.tencent.mm.plugin.appbrand.y component = a0Var.f288037a;
        HashMap map = e.f288051h;
        kotlin.jvm.internal.o.g(component, "component");
        AppBrandRuntime runtime = component.getRuntime();
        if (runtime == null) {
            eVar = null;
        } else {
            HashMap map2 = e.f288051h;
            synchronized (map2) {
                eVar = (e) map2.get(runtime);
                if (eVar == null) {
                    eVar = new e(runtime, null);
                    map2.put(runtime, eVar);
                }
            }
        }
        if (eVar != null) {
            eVar.getClass();
            StringBuilder sb6 = new StringBuilder("name[");
            sb6.append(a0Var.f288038b);
            sb6.append("], callbackId[");
            sb6.append(a0Var.f288040d);
            sb6.append("], appId[");
            com.tencent.mm.plugin.appbrand.y yVar = a0Var.f288037a;
            sb6.append(yVar.getAppId());
            sb6.append("], component[");
            sb6.append(yVar.getComponentId());
            sb6.append(']');
            String string = sb6.toString();
            m2.j("MicroMsg.AppBrandJSApiUserAuthExecutor", "execute " + string, null);
            eVar.b(new c(a0Var, rVar, string));
        }
    }
}
