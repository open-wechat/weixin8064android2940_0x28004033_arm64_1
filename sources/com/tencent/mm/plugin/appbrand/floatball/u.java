package com.tencent.mm.plugin.appbrand.floatball;

import android.os.Looper;
import android.util.Log;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import gl.d4;
import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes8.dex */
public class u {

    /* renamed from: a */
    public final k6 f73714a;

    /* renamed from: d */
    public volatile l f73717d;

    /* renamed from: e */
    public volatile h0 f73718e;

    /* renamed from: f */
    public volatile o0 f73719f;

    /* renamed from: g */
    public volatile l1 f73720g;

    /* renamed from: h */
    public volatile d f73721h;

    /* renamed from: i */
    public volatile c1 f73722i;

    /* renamed from: b */
    public final Deque f73715b = new LinkedBlockingDeque();

    /* renamed from: j */
    public boolean f73723j = false;

    /* renamed from: k */
    public boolean f73724k = false;

    /* renamed from: l */
    public boolean f73725l = false;

    /* renamed from: m */
    public boolean f73726m = false;

    /* renamed from: n */
    public final q3 f73727n = new q3(Looper.getMainLooper());

    /* renamed from: c */
    public final boolean f73716c = "1".equals(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_wxa_appbrand_content_float_guide_enable, "1", true));

    public u(k6 k6Var) {
        this.f73714a = k6Var;
    }

    public static void g(com.tencent.mm.plugin.ball.service.d dVar, AppBrandInitConfig appBrandInitConfig) {
        if (appBrandInitConfig instanceof AppBrandInitConfigWC) {
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
            m2.j("MicroMsg.AppBrandFloatBallLogic", "setReportInfo, floatBallHelper:%s, configAppName:%s", dVar, appBrandInitConfigWC.f72849e);
            dVar.A1().f87674g = appBrandInitConfigWC.f72848d;
            dVar.A1().f87676i = appBrandInitConfigWC.f72849e;
            dVar.A1().f87675h = String.valueOf(appBrandInitConfigWC.f28816z);
            BallReportInfo ballReportInfoA1 = dVar.A1();
            AppBrandStatObject appBrandStatObject = appBrandInitConfigWC.R1;
            ballReportInfoA1.f87672e = appBrandStatObject == null ? 0 : appBrandStatObject.f82713f;
        }
    }

    public final boolean a(int i16) {
        if (this.f73717d != null) {
            this.f73717d.w1();
        }
        if (this.f73717d != null && this.f73717d.p2(i16)) {
            return true;
        }
        if (this.f73718e != null && this.f73718e.p2(i16)) {
            return true;
        }
        if (this.f73719f != null) {
            this.f73719f.p2(i16);
        }
        if (this.f73721h != null && this.f73721h.p2(i16)) {
            return true;
        }
        if (this.f73720g != null) {
            this.f73720g.p2(i16);
        }
        if (this.f73722i != null && this.f73722i.p2(i16)) {
            return true;
        }
        i iVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.w0.c(this.f73714a);
        return iVarC != null && iVarC.p2(i16);
    }

    public final void b(k6 k6Var, boolean z16) {
        l lVar = new l(new n(k6Var.U(), k6Var), k6Var);
        if (z16) {
            lVar.f73691w = true;
        }
        this.f73717d = lVar;
        lVar.x(1, ji1.n.a(k6Var.f70470m, k6Var.f70472o.f72851g));
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        if (appBrandInitConfigWCA0 != null) {
            m2.j("MicroMsg.AppBrandFloatBallHelper", "updateBallInfoWithInitConfig, initConfig:%s", appBrandInitConfigWCA0);
            lVar.f87720d.f87645r = lVar.f73690v.a0().f72850f;
            lVar.f87720d.f87651x = lVar.f73690v.a0().f72849e;
            if (lVar.f73690v.f70472o.f72851g == 1) {
                lVar.f87720d.f87653z = a3.f181960a.getString(R.string.j9);
            } else if (lVar.f73690v.f70472o.f72851g == 2) {
                lVar.f87720d.f87653z = a3.f181960a.getString(R.string.j8);
            } else {
                lVar.f87720d.f87653z = null;
            }
            lVar.f87720d.m("appId", lVar.f73690v.a0().f72848d);
            lVar.f87720d.m(d4.COL_USERNAME, lVar.f73690v.a0().f28810x);
            lVar.f87720d.l("versionType", lVar.f73690v.a0().f72851g);
            g(lVar, appBrandInitConfigWCA0);
            lVar.A1().f87673f = 6;
            lVar.G0();
        }
    }

    public void c(com.tencent.mm.plugin.appbrand.page.z zVar) {
        if (this.f73716c && this.f73726m) {
            if (zVar == null) {
                zVar = this.f73714a.f70485u1;
            }
            if (zVar != null) {
                zVar.r(4);
            }
            this.f73726m = false;
        }
    }

    public void d() {
        m2.j("MicroMsg.AppBrandFloatBallLogic", "destroy, runtime:%s", this.f73714a.f70470m);
        if (this.f73725l) {
            m2.s("MicroMsg.AppBrandFloatBallLogic", "onPluginDestroy retry", null);
            return;
        }
        this.f73725l = true;
        if (this.f73717d != null) {
            this.f73717d.r2();
        }
        if (this.f73718e != null) {
            this.f73718e.r2();
        }
        if (this.f73719f != null) {
            this.f73719f.r2();
        }
        if (this.f73721h != null) {
            this.f73721h.r2();
        }
        if (this.f73720g != null) {
            this.f73720g.r2();
        }
        if (this.f73722i != null) {
            this.f73722i.r2();
        }
        i iVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.w0.c(this.f73714a);
        if (iVarC != null) {
            iVarC.r2();
        }
        c(null);
    }

    public void e(boolean z16) {
        if (!z16) {
            this.f73723j = true;
            if (this.f73717d != null) {
                this.f73717d.r2();
                this.f73717d = null;
                return;
            }
            return;
        }
        if (this.f73714a.q0() || this.f73714a.R) {
            m2.s("MicroMsg.AppBrandFloatBallLogic", "initFloatBallHelper in work thread, but runtime finished", null);
            return;
        }
        if (this.f73714a.U() == null) {
            this.f73723j = true;
            m2.s("MicroMsg.AppBrandFloatBallLogic", "init, context is null", null);
        } else {
            if (this.f73723j && this.f73717d == null) {
                b(this.f73714a, false);
            }
            this.f73723j = false;
        }
    }

    public void f(Runnable runnable) {
        if (this.f73725l) {
            m2.s("MicroMsg.AppBrandFloatBallLogic", "runOnRuntimeInitialized plugin finishing, stack %s", Log.getStackTraceString(new Throwable()));
        } else if (this.f73724k) {
            runnable.run();
        } else {
            this.f73715b.offerLast(runnable);
        }
    }
}
