package rq2;

import bv4.n0;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final bd0.q f348582a;

    /* renamed from: b, reason: collision with root package name */
    public final long f348583b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f348584c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f348585d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f348586e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f348587f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f348588g;

    /* renamed from: h, reason: collision with root package name */
    public final f0 f348589h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f348590i;

    /* renamed from: j, reason: collision with root package name */
    public final String f348591j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f348592k;

    /* renamed from: l, reason: collision with root package name */
    public de5.c f348593l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f348594m;

    /* renamed from: n, reason: collision with root package name */
    public de5.c f348595n;

    /* renamed from: o, reason: collision with root package name */
    public g0 f348596o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f348597p;

    /* renamed from: q, reason: collision with root package name */
    public final b f348598q;

    /* renamed from: r, reason: collision with root package name */
    public final e f348599r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f348600s;

    public o(bd0.q engineGroup, long j16, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, f0 f0Var, di5.l callback) {
        kotlin.jvm.internal.o.g(engineGroup, "engineGroup");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f348582a = engineGroup;
        this.f348583b = j16;
        this.f348584c = z16;
        this.f348585d = z18;
        this.f348586e = z19;
        this.f348587f = z26;
        this.f348588g = z27;
        this.f348589h = f0Var;
        this.f348590i = callback;
        this.f348591j = "MicroMsg.AutoReleaseEngineGroupHelper";
        this.f348594m = new Object();
        g0 g0Var = g0.f348570d;
        this.f348596o = g0Var;
        this.f348597p = new k(this);
        b bVar = new b(this);
        this.f348598q = bVar;
        e eVar = new e(this);
        this.f348599r = eVar;
        y0.a(p1.f293216c);
        engineGroup.f14410q = new a(this);
        if (!z17) {
            a(j16, g0Var);
        }
        boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_flutter_release_liteapp_ref_when_deep_background, true);
        this.f348592k = zNa;
        m2.j("MicroMsg.AutoReleaseEngineGroupHelper", "init releaseEngineGroup:" + z16 + ", interval:" + j16 + ", recreate:" + j16 + ", releaseLiteAppRef:" + zNa + ", releaseInBackground:" + z19, null);
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(bVar);
        ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(eVar);
        b();
    }

    public final void a(long j16, g0 releaseType) {
        kotlin.jvm.internal.o.g(releaseType, "releaseType");
        if (j16 < 0) {
            return;
        }
        m2.j(this.f348591j, "checkRelease, isDeepBackground:" + this.f348600s + ", releaseEngineGroup:" + this.f348584c, null);
        de5.c cVar = this.f348595n;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f348595n = null;
        if (this.f348582a.g() == 0) {
            m2.j(this.f348591j, "checkRelease: post release " + j16 + ", releaseType:" + releaseType, null);
            this.f348596o = releaseType;
            u0 u0Var = t0.f344539d;
            Runnable runnable = this.f348597p;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            Objects.requireNonNull(runnable);
            this.f348595n = t0Var.w(runnable, j16, "IFlutterEngineService.serial");
        }
    }

    public final void b() {
        if (this.f348589h == null) {
            return;
        }
        synchronized (this.f348594m) {
            if (this.f348593l != null) {
                return;
            }
            this.f348593l = ((t0) t0.f344539d).d(new n(this), 60000L, 60000L);
        }
    }
}
