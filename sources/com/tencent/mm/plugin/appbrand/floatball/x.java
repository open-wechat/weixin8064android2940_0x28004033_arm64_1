package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f73736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f73737e;

    public x(u uVar, k6 k6Var) {
        this.f73737e = uVar;
        this.f73736d = k6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f73736d.q0() || this.f73736d.R) {
            m2.s("MicroMsg.AppBrandFloatBallLogic", "initFloatBallHelper in work thread, but runtime finished", null);
            return;
        }
        if (this.f73736d.U() == null) {
            this.f73737e.f73723j = true;
            m2.s("MicroMsg.AppBrandFloatBallLogic", "init, context is null", null);
            return;
        }
        if (this.f73737e.f73717d != null) {
            this.f73737e.f73717d.r2();
        }
        this.f73737e.b(this.f73736d, true);
        if (this.f73737e.f73718e != null) {
            this.f73737e.f73718e.r2();
        }
        n nVar = new n(this.f73736d.U(), this.f73736d);
        this.f73737e.f73718e = new h0(nVar, this.f73736d);
        this.f73737e.f73718e.x(7, ji1.n.b(this.f73736d.f70470m, this.f73736d.f70472o.f72851g));
        h0 h0Var = this.f73737e.f73718e;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = this.f73736d.a0();
        h0Var.getClass();
        if (appBrandInitConfigWCA0 != null) {
            m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "updateBallInfoWithInitConfig, initConfig:%s", appBrandInitConfigWCA0);
            h0Var.f87720d.f87645r = h0Var.f73674v.a0().f72850f;
            h0Var.f87720d.f87651x = h0Var.f73674v.a0().f72849e;
            if (h0Var.f73674v.f70472o.f72851g == 1) {
                h0Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46015j9);
            } else if (h0Var.f73674v.f70472o.f72851g == 2) {
                h0Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46014j8);
            } else {
                h0Var.f87720d.f87653z = null;
            }
            h0Var.f87720d.m("appId", h0Var.f73674v.a0().f72848d);
            h0Var.f87720d.m(d4.COL_USERNAME, h0Var.f73674v.a0().f28810x);
            h0Var.f87720d.l("versionType", h0Var.f73674v.a0().f72851g);
            u.g(h0Var, appBrandInitConfigWCA0);
            h0Var.A1().f87673f = 2;
            h0Var.G0();
        }
        if (this.f73737e.f73719f != null) {
            this.f73737e.f73719f.r2();
        }
        n nVar2 = new n(this.f73736d.U(), this.f73736d);
        this.f73737e.f73719f = new o0(nVar2, this.f73736d);
        this.f73737e.f73719f.x(17, ji1.n.b(this.f73736d.f70470m, this.f73736d.f70472o.f72851g));
        o0 o0Var = this.f73737e.f73719f;
        AppBrandInitConfigWC appBrandInitConfigWCA02 = this.f73736d.a0();
        o0Var.getClass();
        if (appBrandInitConfigWCA02 != null) {
            m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "updateBallInfoWithInitConfig, initConfig:%s", appBrandInitConfigWCA02);
            o0Var.f87720d.f87645r = o0Var.f73701v.a0().f72850f;
            o0Var.f87720d.f87651x = o0Var.f73701v.a0().f72849e;
            if (o0Var.f73701v.f70472o.f72851g == 1) {
                o0Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46015j9);
            } else if (o0Var.f73701v.f70472o.f72851g == 2) {
                o0Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46014j8);
            } else {
                o0Var.f87720d.f87653z = null;
            }
            o0Var.f87720d.m("appId", o0Var.f73701v.a0().f72848d);
            o0Var.f87720d.m(d4.COL_USERNAME, o0Var.f73701v.a0().f28810x);
            o0Var.f87720d.l("versionType", o0Var.f73701v.a0().f72851g);
            u.g(o0Var, appBrandInitConfigWCA02);
            o0Var.A1().f87673f = 12;
            o0Var.G0();
        }
        if (this.f73737e.f73721h != null) {
            this.f73737e.f73721h.r2();
        }
        n nVar3 = new n(this.f73736d.U(), this.f73736d);
        this.f73737e.f73721h = new d(nVar3, this.f73736d);
        this.f73737e.f73721h.x(18, ji1.n.a(this.f73736d.f70470m, this.f73736d.f70472o.f72851g));
        d dVar = this.f73737e.f73721h;
        AppBrandInitConfigWC appBrandInitConfigWCA03 = this.f73736d.a0();
        if (appBrandInitConfigWCA03 != null) {
            m2.j(dVar.f73650v, "updateBallInfoWithInitConfig, initConfig:%s", appBrandInitConfigWCA03);
            dVar.f87720d.f87645r = dVar.f73651w.a0().f72850f;
            dVar.f87720d.f87651x = dVar.x2();
            if (dVar.f73651w.f70472o.f72851g == 1) {
                dVar.f87720d.f87653z = a3.f181960a.getString(R.string.f46015j9);
            } else if (dVar.f73651w.f70472o.f72851g == 2) {
                dVar.f87720d.f87653z = a3.f181960a.getString(R.string.f46014j8);
            } else {
                dVar.f87720d.f87653z = null;
            }
            dVar.G0();
        } else {
            dVar.getClass();
        }
        if (this.f73737e.f73720g != null) {
            this.f73737e.f73720g.r2();
        }
        m1 m1Var = new m1(this.f73736d.U(), this.f73736d);
        this.f73737e.f73720g = new l1(m1Var, this.f73736d);
        this.f73737e.f73720g.x(19, ji1.n.b(this.f73736d.f70470m, this.f73736d.f70472o.f72851g));
        l1 l1Var = this.f73737e.f73720g;
        AppBrandInitConfigWC appBrandInitConfigWCA04 = this.f73736d.a0();
        l1Var.getClass();
        if (appBrandInitConfigWCA04 != null) {
            m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "updateBallInfoWithInitConfig, initConfig:%s", appBrandInitConfigWCA04);
            l1Var.f87720d.f87645r = l1Var.f73693v.a0().f72850f;
            l1Var.f87720d.f87651x = l1Var.f73693v.a0().f72849e;
            if (l1Var.f73693v.f70472o.f72851g == 1) {
                l1Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46015j9);
            } else if (l1Var.f73693v.f70472o.f72851g == 2) {
                l1Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46014j8);
            } else {
                l1Var.f87720d.f87653z = null;
            }
            l1Var.f87720d.m("appId", l1Var.f73693v.a0().f72848d);
            l1Var.f87720d.m(d4.COL_USERNAME, l1Var.f73693v.a0().f28810x);
            l1Var.f87720d.l("versionType", l1Var.f73693v.a0().f72851g);
            u.g(l1Var, appBrandInitConfigWCA04);
            l1Var.A1().f87673f = 14;
            l1Var.G0();
        }
        if (this.f73737e.f73722i != null) {
            this.f73737e.f73722i.r2();
        }
        m1 m1Var2 = new m1(this.f73736d.U(), this.f73736d);
        this.f73737e.f73722i = new c1(m1Var2, this.f73736d);
        this.f73737e.f73722i.x(40, ji1.n.b(this.f73736d.f70470m, this.f73736d.f70472o.f72851g));
        c1 c1Var = this.f73737e.f73722i;
        AppBrandInitConfigWC appBrandInitConfigWCA05 = this.f73736d.a0();
        if (appBrandInitConfigWCA05 != null) {
            m2.j(c1Var.f73645v, "updateBallInfoWithInitConfig, initConfig:%s", appBrandInitConfigWCA05);
            c1Var.f87720d.f87645r = c1Var.f73646w.a0().f72850f;
            c1Var.f87720d.f87651x = c1Var.y2();
            if (c1Var.f73646w.f70472o.f72851g == 1) {
                c1Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46015j9);
            } else if (c1Var.f73646w.f70472o.f72851g == 2) {
                c1Var.f87720d.f87653z = a3.f181960a.getString(R.string.f46014j8);
            } else {
                c1Var.f87720d.f87653z = null;
            }
            if (c1Var.E) {
                c1Var.F = false;
                BallInfo.BallButtonInfo ballButtonInfo = c1Var.f87720d.f87642o;
                ballButtonInfo.f87664n = true;
                ballButtonInfo.f87665o = true;
                ballButtonInfo.f87668r = true;
            }
            c1Var.f87720d.m("appId", c1Var.f73646w.a0().f72848d);
            c1Var.f87720d.m(d4.COL_USERNAME, c1Var.f73646w.a0().f28810x);
            c1Var.f87720d.l("versionType", c1Var.f73646w.a0().f72851g);
            u.g(c1Var, appBrandInitConfigWCA05);
            c1Var.A1().f87673f = 27;
            c1Var.G0();
        } else {
            c1Var.getClass();
        }
        this.f73736d.e1(new w(this));
    }
}
