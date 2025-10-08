package rd5;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class t0 implements u0, g {

    /* renamed from: d */
    public static volatile u0 f344539d;

    /* renamed from: e */
    public static volatile g f344540e;

    /* renamed from: a */
    public final AtomicBoolean f344541a = new AtomicBoolean(false);

    /* renamed from: b */
    public volatile c f344542b;

    /* renamed from: c */
    public final ce5.l f344543c;

    public t0(c cVar) {
        this.f344542b = cVar;
        this.f344543c = new ce5.l(cVar);
    }

    public boolean A(String str) {
        Objects.requireNonNull(str);
        ee5.b bVar = (ee5.b) ee5.b.f220768e.get(str);
        if (bVar == null) {
            return false;
        }
        bVar.f220771b.a();
        return true;
    }

    public de5.c B(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return z(runnable, 0L, false);
    }

    public de5.c C(Callable callable) {
        Objects.requireNonNull(callable);
        return (de5.c) new yd5.g(callable).f(new b0(this, 0L)).f(new a0(this, false)).g();
    }

    public de5.c D(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return z(runnable, 0L, true);
    }

    public de5.c E(Runnable runnable, long j16) {
        Objects.requireNonNull(runnable);
        return z(runnable, j16, false);
    }

    public de5.c a(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return w(runnable, 0L, null);
    }

    public de5.c b(Runnable runnable, String str) {
        Objects.requireNonNull(runnable);
        return w(runnable, 0L, str);
    }

    public de5.c c(Callable callable) {
        Objects.requireNonNull(callable);
        return x(callable, 0L, null);
    }

    public de5.c d(Runnable runnable, long j16, long j17) {
        Objects.requireNonNull(runnable);
        return v(runnable, j16, j17, false);
    }

    public de5.c e(Runnable runnable, long j16, long j17) {
        Objects.requireNonNull(runnable);
        return v(runnable, j16, j17, true);
    }

    public Map f() {
        ((be5.a) ae5.j.f2765a).getClass();
        HashMap map = new HashMap();
        HashMap map2 = be5.a.f14840a;
        synchronized (map2) {
            for (ae5.g gVar : map2.values()) {
                int i16 = gVar.f2760c.get();
                if (i16 > 0) {
                    map.put(gVar.f2759b, Integer.valueOf(i16));
                }
            }
        }
        return map;
    }

    public de5.c g(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return j(runnable, 0L);
    }

    public de5.c h(Runnable runnable, String str) {
        Objects.requireNonNull(runnable);
        return k(runnable, 0L, str);
    }

    public de5.c i(Runnable runnable, String str) {
        Objects.requireNonNull(runnable);
        return y(runnable, 0L, str, true);
    }

    public de5.c j(Runnable runnable, long j16) {
        Objects.requireNonNull(runnable);
        return (de5.c) new yd5.g(runnable).f(new v(this, j16)).f(new s0(this)).g();
    }

    public de5.c k(Runnable runnable, long j16, String str) {
        Objects.requireNonNull(runnable);
        return y(runnable, j16, str, false);
    }

    public de5.c l(Callable callable, long j16) {
        Objects.requireNonNull(callable);
        return (de5.c) new yd5.g(callable).f(new g0(this, j16)).f(new e0(this)).g();
    }

    public de5.c m(Callable callable, long j16, String str) {
        Objects.requireNonNull(callable);
        return (de5.c) new yd5.g(callable).f(new k0(this, j16, str)).f(new j0(this, false)).g();
    }

    public f n(String str, int i16, int i17, BlockingQueue blockingQueue) {
        return new f(str, i16, i17, blockingQueue, new d());
    }

    public f o(String str) {
        return new f(str, 1, 1, new LinkedBlockingQueue(), new d());
    }

    public de5.c p(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return t(runnable, 0L, null);
    }

    public de5.c q(Runnable runnable, String str) {
        Objects.requireNonNull(runnable);
        return t(runnable, 0L, str);
    }

    public de5.c r(Callable callable) {
        Objects.requireNonNull(callable);
        return u(callable, 0L, null);
    }

    public de5.c s(Runnable runnable, long j16) {
        Objects.requireNonNull(runnable);
        return t(runnable, j16, null);
    }

    public final de5.c t(Runnable runnable, long j16, String str) {
        return (de5.c) new yd5.g(runnable).f(new p0(this, j16, str)).f(new o0(this)).g();
    }

    public final de5.c u(Callable callable, long j16, String str) {
        return (de5.c) new yd5.g(callable).f(new d0(this, j16, str)).f(new c0(this)).g();
    }

    public final de5.c v(Runnable runnable, long j16, long j17, boolean z16) {
        return (de5.c) new yd5.g(runnable).f(new z(this, j16, j17, z16)).f(new y(this)).g();
    }

    public final de5.c w(Runnable runnable, long j16, String str) {
        return (de5.c) new yd5.g(runnable).f(new r0(this, j16, str)).f(new q0(this)).g();
    }

    public final de5.c x(Callable callable, long j16, String str) {
        return (de5.c) new yd5.g(callable).f(new i0(this, j16, str)).f(new h0(this)).g();
    }

    public final de5.c y(Runnable runnable, long j16, String str, boolean z16) {
        return (de5.c) new yd5.g(runnable).f(new x(this, j16, str)).f(new w(this, z16)).g();
    }

    public final de5.c z(Runnable runnable, long j16, boolean z16) {
        return (de5.c) new yd5.g(runnable).f(new n0(this, j16)).f(new m0(this, z16)).g();
    }
}
