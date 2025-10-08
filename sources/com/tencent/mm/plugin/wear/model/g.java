package com.tencent.mm.plugin.wear.model;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelbase.s0;
import com.tencent.mm.modelbase.t0;
import com.tencent.mm.repairer.config.global.RepairerConfigWearDisable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.k8;
import ht4.y0;
import java.util.concurrent.ConcurrentHashMap;
import nt0.n8;

@cv4.b
/* loaded from: classes10.dex */
public class g extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public fh4.u f171387d;

    /* renamed from: e, reason: collision with root package name */
    public fh4.v f171388e;

    /* renamed from: f, reason: collision with root package name */
    public p f171389f;

    /* renamed from: g, reason: collision with root package name */
    public u f171390g;

    /* renamed from: h, reason: collision with root package name */
    public b0 f171391h;

    /* renamed from: i, reason: collision with root package name */
    public o f171392i;

    /* renamed from: m, reason: collision with root package name */
    public WearMessageLogic f171393m;

    /* renamed from: n, reason: collision with root package name */
    public e0 f171394n;

    /* renamed from: o, reason: collision with root package name */
    public g0 f171395o;

    /* renamed from: p, reason: collision with root package name */
    public t0 f171396p;

    public g() {
        m2.j("MicroMsg.Wear.SubCoreWear", "Create SubCore, classLoader=%s", g.class.getClassLoader());
    }

    public static g aa() {
        return (g) n0.c(g.class);
    }

    public static o da() {
        aa().requireAccountInitialized();
        return aa().f171392i;
    }

    public static p fa() {
        aa().requireAccountInitialized();
        return aa().f171389f;
    }

    public static u ga() {
        aa().requireAccountInitialized();
        return aa().f171390g;
    }

    public static b0 ma() {
        if (aa().f171391h == null) {
            aa().f171391h = new b0();
        }
        return aa().f171391h;
    }

    public static fh4.v sa() {
        aa().requireAccountInitialized();
        return aa().f171388e;
    }

    public static g0 ya() {
        aa().requireAccountInitialized();
        return aa().f171395o;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.Wear.SubCoreWear", "onAccountPostReset, updated=%b", null);
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigWearDisable()) == 1) {
            m2.j("MicroMsg.Wear.SubCoreWear", "disable wear", null);
            return;
        }
        this.f171387d = new fh4.u();
        this.f171388e = new fh4.v();
        this.f171395o = new g0();
        this.f171390g = new u();
        this.f171391h = new b0();
        this.f171392i = new o();
        this.f171389f = new p();
        this.f171393m = new WearMessageLogic();
        this.f171394n = new e0();
        hh4.a aVar = new hh4.a();
        this.f171396p = aVar;
        ConcurrentHashMap concurrentHashMap = s0.f66666a;
        m2.j("MicroMsg.IMessageExtension.Factory", "registerExtensionFor %s, %s", 63, aVar);
        s0.f66666a.put(63, aVar);
        this.f171387d.a(this.f171389f.f171412b);
        this.f171387d.a(this.f171389f.f171413c);
        this.f171387d.a(this.f171389f.f171414d);
        this.f171387d.a(new fh4.i());
        this.f171387d.a(new fh4.h());
        this.f171387d.a(new fh4.e());
        this.f171387d.a(new fh4.d());
        this.f171387d.a(new fh4.f());
        this.f171387d.a(new fh4.g());
        this.f171387d.a(new fh4.l());
        this.f171387d.a(new fh4.o());
        this.f171387d.a(new fh4.q());
        this.f171387d.a(new fh4.p());
        this.f171387d.a(new fh4.m());
        this.f171395o.a(new e(this));
        g0 g0Var = this.f171395o;
        f fVar = new f(this);
        q3 q3Var = g0Var.f171397a;
        if (q3Var != null) {
            q3Var.sendMessageDelayed(q3Var.obtainMessage(0, fVar), 5000L);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        t0 t0Var = this.f171396p;
        ConcurrentHashMap concurrentHashMap = s0.f66666a;
        m2.j("MicroMsg.IMessageExtension.Factory", "unregisterExtensionFor %s, %s", 63, t0Var);
        s0.f66666a.remove(63);
        this.f171396p = null;
        m2.j("MicroMsg.Wear.SubCoreWear", "onAccountRelease", null);
        fh4.u uVar = this.f171387d;
        if (uVar != null) {
            uVar.f229402a.clear();
            this.f171387d = null;
        }
        this.f171388e = null;
        u uVar2 = this.f171390g;
        if (uVar2 != null) {
            uVar2.f171423g.d();
            uVar2.f171419c.dead();
            uVar2.f171420d.dead();
            uVar2.f171421e.dead();
            uVar2.f171422f.dead();
            uVar2.f171424h.dead();
            uVar2.f171425i.dead();
            uVar2.f171426j.dead();
            uVar2.f171427k.dead();
            uVar2.f171429m.dead();
            ((k8) n8.b().v()).cb(uVar2.f171428l);
            this.f171390g = null;
        }
        b0 b0Var = this.f171391h;
        if (b0Var != null) {
            b0Var.getClass();
            this.f171391h = null;
        }
        o oVar = this.f171392i;
        if (oVar != null) {
            oVar.f171408e.dead();
            ((y0) n8.b().r()).e(oVar.f171409f);
            oVar.f171410g.d();
            this.f171392i = null;
        }
        p pVar = this.f171389f;
        if (pVar != null) {
            ((bh4.a) pVar.f171411a).f16172a.disconnect();
            pVar.f171415e.b();
            this.f171389f = null;
        }
        WearMessageLogic wearMessageLogic = this.f171393m;
        if (wearMessageLogic != null) {
            wearMessageLogic.getClass();
            a3.f181960a.unregisterReceiver(wearMessageLogic);
            this.f171393m = null;
        }
        g0 g0Var = this.f171395o;
        if (g0Var != null) {
            g0Var.f171397a.quit();
            this.f171395o = null;
        }
        e0 e0Var = this.f171394n;
        if (e0Var != null) {
            a3.f181960a.unregisterReceiver(e0Var.f171385a);
            this.f171394n = null;
        }
    }
}
