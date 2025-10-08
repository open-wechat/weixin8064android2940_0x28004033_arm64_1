package bf;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;
import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final f f14941a;

    /* renamed from: b, reason: collision with root package name */
    public final j f14942b;

    /* renamed from: c, reason: collision with root package name */
    public final l f14943c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f14944d;

    /* renamed from: e, reason: collision with root package name */
    public final c1 f14945e;

    /* renamed from: f, reason: collision with root package name */
    public c2 f14946f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14947g;

    /* renamed from: h, reason: collision with root package name */
    public final e4 f14948h;

    /* renamed from: i, reason: collision with root package name */
    public final e4 f14949i;

    /* renamed from: j, reason: collision with root package name */
    public final q f14950j;

    /* renamed from: k, reason: collision with root package name */
    public a f14951k;

    /* renamed from: l, reason: collision with root package name */
    public di5.a f14952l;

    /* renamed from: m, reason: collision with root package name */
    public int f14953m;

    public o0(f castContext, j castListener, l castReportHandler) {
        kotlin.jvm.internal.o.g(castContext, "castContext");
        kotlin.jvm.internal.o.g(castListener, "castListener");
        kotlin.jvm.internal.o.g(castReportHandler, "castReportHandler");
        this.f14941a = castContext;
        this.f14942b = castListener;
        this.f14943c = castReportHandler;
        this.f14944d = ((o1) castContext).f14956e.getContext();
        this.f14945e = new c1(null, 1, null);
        this.f14948h = new e4(Looper.getMainLooper(), (d4) new u(this), true);
        this.f14949i = new e4(Looper.getMainLooper(), (d4) new c0(this), true);
        this.f14950j = new q(this);
    }

    public static final void a(o0 o0Var, m mVar) {
        o0Var.getClass();
        synchronized (o0.class) {
            rn5.l lVarC = un5.f.f374462d.c(y21.a.a());
            k0 k0Var = new k0(o0Var, mVar);
            tn5.c cVar = tn5.d.f366045a;
            rn5.l.b(new un5.k(lVarC.f347593d, new un5.s(new wn5.a(cVar, cVar, k0Var)))).e();
        }
    }

    public final void b() {
        m2.j("MicroMsg.MediaCastController", "onDestroy", null);
        ((rd5.t0) rd5.t0.f344539d).B(new p(this));
        f();
        this.f14949i.d();
        this.f14948h.d();
        this.f14945e.a();
    }

    public final void c(int i16, a aVar) {
        this.f14951k = aVar;
        c1 c1Var = this.f14945e;
        if (c1Var.c().f360321e.f360333a == t21.j.Paused) {
            m2.j("MicroMsg.MediaCastController", "play: continue", null);
            c1Var.c().c(new x(this, i16));
        } else {
            m2.j("MicroMsg.MediaCastController", "play: playNew", null);
            c1Var.c().e(new a0(this, i16));
        }
        this.f14942b.m();
    }

    public final void d(boolean z16, boolean z17) {
        NetworkInfo networkInfo;
        Context context = a3.f181960a;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (!((connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(1)) == null) ? false : networkInfo.isConnected())) {
            ((rd5.t0) rd5.t0.f344539d).B(new e0(context));
            m2.s("MicroMsg.MediaCastController", "searchDevice: wifi is not connected", null);
        }
        if (!z17) {
            this.f14945e.a();
        }
        c1 c1Var = this.f14945e;
        c1Var.getClass();
        m2.j("MicroMsg.MediaCastDeviceManager", "prepareAndSearchDevice", null);
        if (c1Var.f()) {
            t21.b.b().c(c1Var.f14873i);
            c1Var.e();
            c1Var.f14871g.a(rn5.l.b(new un5.o(10L, TimeUnit.SECONDS, Schedulers.computation())).g(new z0(c1Var)));
        }
        ((rd5.t0) rd5.t0.f344539d).B(new i0(this, z17, z16));
    }

    public final void e(int i16) {
        m2.j("MicroMsg.MediaCastController", "setVolume: " + i16, null);
        t21.h hVarC = this.f14945e.c();
        l0 l0Var = new l0();
        t21.l lVar = hVarC.f360320d;
        if (lVar != null) {
            hVarC.f360318b.g(new s21.l(hVarC.a(lVar), hVarC.f360320d.f360334a, i16), l0Var);
        }
    }

    public final void f() {
        c1 c1Var = this.f14945e;
        c1Var.c().h();
        c1Var.c().i();
        c1Var.c().f360324h = null;
    }
}
