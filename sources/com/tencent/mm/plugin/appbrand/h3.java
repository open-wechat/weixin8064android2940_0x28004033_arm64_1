package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class h3 extends e3 {

    /* renamed from: b */
    public final k6 f73817b;

    /* renamed from: f */
    public volatile n4 f73821f;

    /* renamed from: g */
    public volatile com.tencent.mm.plugin.appbrand.page.h7 f73822g;

    /* renamed from: h */
    public volatile com.tencent.mm.plugin.appbrand.service.c0 f73823h;

    /* renamed from: m */
    public e65.q f73828m;

    /* renamed from: n */
    public e65.q f73829n;

    /* renamed from: d */
    public volatile boolean f73819d = false;

    /* renamed from: e */
    public volatile boolean f73820e = false;

    /* renamed from: i */
    public final AtomicBoolean f73824i = new AtomicBoolean(false);

    /* renamed from: j */
    public final AtomicBoolean f73825j = new AtomicBoolean(false);

    /* renamed from: k */
    public final AtomicBoolean f73826k = new AtomicBoolean(false);

    /* renamed from: l */
    public final LinkedList f73827l = new LinkedList();

    /* renamed from: c */
    public final je.c f73818c = new je.c(new z3(this), 2);

    public h3(k6 k6Var) {
        this.f73817b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void a() {
        g("interrupt()", new Object[0]);
        this.f73819d = true;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f73823h;
        this.f73823h = null;
        if (c0Var != null) {
            try {
                c0Var.F();
            } catch (Throwable th6) {
                g("interrupt() cleanup service e=%s", th6);
            }
        }
        e65.q qVar = this.f73828m;
        if (qVar != null) {
            qVar.e(true);
        }
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f73822g;
        this.f73822g = null;
        if (h7Var != null) {
            try {
                h7Var.F();
            } catch (Throwable th7) {
                g("interrupt() cleanup page e=%s", th7);
            }
        }
        e65.q qVar2 = this.f73829n;
        if (qVar2 != null) {
            qVar2.e(true);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "AppBrandRuntimeBoostStrategy";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        je.c cVar = new je.c(new f4(this), 2);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f73817b.f70470m, KSProcessWeAppLaunch.stepInstallLibraries);
        lz.h hVar = (lz.h) bv4.n0.c(lz.h.class);
        g4 g4Var = new g4(this, cVar);
        ((kz.a) hVar).getClass();
        com.tencent.mm.plugin.expansions.i0.c(g4Var);
        com.tencent.mm.plugin.appbrand.launching.d2.a(this.f73817b, new h4(this, cVar));
    }

    public final String f() {
        return String.format(Locale.US, "Runtime[%s %d %s]~~%d~~ ", this.f73817b.f70470m, Integer.valueOf(this.f73817b.f70472o.f72851g), com.tencent.mm.plugin.appbrand.task.v0.c(this.f73817b.L1()).name(), Integer.valueOf(hashCode()));
    }

    public final void g(String str, Object... objArr) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandRuntimeBoostStrategy[preload]", f() + str, objArr);
    }

    public final void h(String str, Object... objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandRuntimeBoostStrategy[preload]", f() + str, objArr);
    }

    public final ma5.g i(String str) {
        e4 e4Var = new e4(this, str);
        e4Var.m(this.f73817b);
        e4Var.N(new Object[0]);
        return e4Var;
    }

    public final void j() {
        if (this.f73824i.getAndSet(true)) {
            return;
        }
        this.f73818c.a();
    }

    public final void k() {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var;
        if (this.f73825j.getAndSet(true)) {
            return;
        }
        if (this.f73823h != null && !this.f73819d) {
            k6 k6Var = this.f73817b;
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f73823h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onServiceProvidedBeforeRealInit, appId:%s, preloadedService:%s", k6Var.f70470m, c0Var);
            c0Var.e("onWxServiceInit", "", 0);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            if (x61.f0.f420932h == null) {
                x61.f0.f420932h = new x61.e0();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                intentFilter.addAction("android.location.PROVIDERS_CHANGED");
                if (Build.VERSION.SDK_INT >= 28) {
                    intentFilter.addAction("android.app.action.APP_BLOCK_STATE_CHANGED");
                }
                context.getApplicationContext().registerReceiver(x61.f0.f420932h, intentFilter);
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                x61.f0.f420935n.set(com.tencent.mm.sdk.platformtools.l2.a());
                x61.f0.f420936o.set(com.tencent.mm.sdk.platformtools.l2.b());
                x61.f0.f420934m.set(wifiManager.isWifiEnabled());
                x61.f0.f420937p.set(new s3.l1(context).a());
                x61.f0.f420933i.set(true);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onWxServiceInitSent appId:%s", k6Var.f70470m);
            String str = k6Var.a0().f72853i == null ? "" : k6Var.a0().f72853i;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_appbrand_precompile_js_file, false) && (f139120e = c0Var.getF139120e()) != null && (l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class)) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "precompiling appId:%s entryPagePath:%s", k6Var.f70470m, str);
                l0Var.precompile(k6Var.f70470m, str);
            }
            c0Var.U = k6Var.a0().J1;
            o7 o7Var = new o7(k6Var);
            synchronized (c0Var.E) {
                if (c0Var.F != null) {
                    o7Var.a(c0Var.F);
                } else {
                    synchronized (c0Var.H) {
                        c0Var.H.add(o7Var);
                    }
                }
            }
            if (k6Var.f79163k2 != null) {
                k6Var.f79163k2.b();
            }
        }
        this.f73818c.a();
    }

    public void l(n4 n4Var) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var;
        if (!this.f73819d && (c0Var = this.f73823h) != null && !this.f73817b.L1() && this.f73817b.a0().d() && c0Var.A) {
            ne.j0 j0Var = ne.j0.f310591a;
            if (j0Var.b() && j0Var.a(c0Var.z())) {
                c0Var.Q0();
            }
        }
        if (this.f73829n == null || this.f73819d) {
            h("tryPreloadBeforeResourceDone mPageViewPipeline null || mProcessExpired", new Object[0]);
            return;
        }
        if (this.f73820e) {
            h("tryPreloadBeforeResourceDone function already appended by reason[%s]", this.f73821f);
            return;
        }
        h("tryPreloadBeforeResourceDone tryDoAheadPreloadPageView by reason[%s]", n4Var);
        this.f73820e = true;
        this.f73821f = n4Var;
        if (this.f73829n.f219440d) {
            h("mPageViewPipeline has stopped", new Object[0]);
        } else {
            this.f73829n.u(new w3(this, n4Var));
        }
    }
}
