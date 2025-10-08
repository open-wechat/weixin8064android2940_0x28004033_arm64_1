package u81;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.concurrent.TimeUnit;
import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public final class c1 {

    /* renamed from: a */
    public final ze.f f371316a;

    /* renamed from: b */
    public final kf.a f371317b;

    /* renamed from: c */
    public final t81.u f371318c;

    /* renamed from: d */
    public int f371319d;

    /* renamed from: e */
    public final k1 f371320e;

    /* renamed from: f */
    public w f371321f;

    /* renamed from: g */
    public final g f371322g;

    /* renamed from: h */
    public di5.a f371323h;

    /* renamed from: i */
    public int f371324i;

    /* renamed from: j */
    public boolean f371325j;

    /* renamed from: k */
    public final e4 f371326k;

    /* renamed from: l */
    public di5.a f371327l;

    /* renamed from: m */
    public final b1 f371328m;

    /* renamed from: n */
    public final e4 f371329n;

    /* renamed from: o */
    public boolean f371330o;

    /* renamed from: p */
    public final e4 f371331p;

    public c1(ze.f invokeContext, kf.a eventHandler, t81.u videoCastHandler) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        kotlin.jvm.internal.o.g(eventHandler, "eventHandler");
        kotlin.jvm.internal.o.g(videoCastHandler, "videoCastHandler");
        this.f371316a = invokeContext;
        this.f371317b = eventHandler;
        this.f371318c = videoCastHandler;
        this.f371319d = -1;
        this.f371320e = new k1();
        this.f371322g = (g) bv4.n0.c(g.class);
        this.f371326k = new e4(new l0(this), false);
        this.f371328m = new b1(this);
        this.f371329n = new e4(new m0(this), true);
        this.f371331p = new e4(new d0(this), true);
    }

    public static final void a(c1 c1Var, x xVar) {
        c1Var.getClass();
        synchronized (c1.class) {
            rn5.l lVarC = un5.f.f374462d.c(y21.a.a());
            x0 x0Var = new x0(c1Var, xVar);
            tn5.c cVar = tn5.d.f366045a;
            rn5.l.b(new un5.k(lVarC.f347593d, new un5.s(new wn5.a(cVar, cVar, x0Var)))).e();
        }
    }

    public final void b() {
        m2.j("MicroMsg.VideoCast.VideoCastController", "onDestroy", null);
        x3.h(new z(this));
        k1 k1Var = this.f371320e;
        k1Var.b().h();
        k1Var.b().i();
        k1Var.b().f360324h = null;
        this.f371329n.d();
        k1Var.a();
        f();
        this.f371326k.d();
    }

    public final void c(int i16, int i17) {
        this.f371319d = i17;
        this.f371325j = false;
        k1 k1Var = this.f371320e;
        t21.j jVar = k1Var.b().f360321e.f360333a;
        t21.j jVar2 = t21.j.Paused;
        kf.a aVar = this.f371317b;
        if (jVar == jVar2) {
            m2.j("MicroMsg.VideoCast.VideoCastController", "play: continue", null);
            k1Var.b().c(new g0(this, i16, i17));
            ((t81.g) aVar).c();
        } else {
            m2.j("MicroMsg.VideoCast.VideoCastController", "play: playNew", null);
            k1Var.b().e(new j0(this, i16, i17));
            ((t81.g) aVar).c();
        }
    }

    public final void d(boolean z16, boolean z17) {
        NetworkInfo networkInfo;
        x3.h(new s0(this, z17, z16));
        if (!z17) {
            this.f371320e.a();
        }
        this.f371320e.f371374f = new u0(this);
        ConnectivityManager connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
        if (!((connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(1)) == null) ? false : networkInfo.isConnected())) {
            ((rd5.t0) rd5.t0.f344539d).B(new v0(this));
            m2.s("MicroMsg.VideoCast.VideoCastController", "searchDevice: wifi is not connected", null);
        }
        k1 k1Var = this.f371320e;
        k1Var.getClass();
        m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", "prepare", null);
        if (k1Var.d()) {
            t21.b.b().c(k1Var.f371378j);
            k1Var.c();
            k1Var.f371375g.a(rn5.l.b(new un5.o(10L, TimeUnit.SECONDS, Schedulers.computation())).g(new g1(k1Var)));
        }
    }

    public final void e(int i16) {
        m2.j("MicroMsg.VideoCast.VideoCastController", "setVolume: " + i16, null);
        t21.h hVarB = this.f371320e.b();
        y0 y0Var = new y0(this);
        t21.l lVar = hVarB.f360320d;
        if (lVar != null) {
            hVarB.f360318b.g(new s21.l(hVarB.a(lVar), hVarB.f360320d.f360334a, i16), y0Var);
        }
    }

    public final void f() {
        e4 e4Var = this.f371331p;
        if (e4Var.e()) {
            return;
        }
        e4Var.d();
        this.f371330o = true;
    }
}
