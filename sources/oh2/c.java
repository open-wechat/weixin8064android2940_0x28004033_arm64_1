package oh2;

import ah0.v;
import android.os.SystemClock;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;
import oh5.n;
import qp2.x;

/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: d, reason: collision with root package name */
    public String f319591d = "Finder.Nearby.Preload." + getClass().getSimpleName() + "_@" + hashCode();

    /* renamed from: e, reason: collision with root package name */
    public final int f319592e;

    /* renamed from: f, reason: collision with root package name */
    public final int f319593f;

    /* renamed from: g, reason: collision with root package name */
    public x f319594g;

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantLock f319595h;

    /* renamed from: i, reason: collision with root package name */
    public final Condition f319596i;

    /* renamed from: m, reason: collision with root package name */
    public final aq2.c f319597m;

    /* renamed from: n, reason: collision with root package name */
    public volatile a f319598n;

    public c() {
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((n) a20.K).getValue()).p()).intValue();
        this.f319592e = iIntValue;
        int iIntValue2 = ((Number) a20Var.u0().p()).intValue();
        this.f319593f = iIntValue2;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f319595h = reentrantLock;
        this.f319596i = reentrantLock.newCondition();
        this.f319597m = new aq2.c(this.f319591d);
        this.f319598n = a.f319583d;
        m2.j(this.f319591d, "init WAITING_PRELOAD_TIMEOUT_MS:" + iIntValue + " PRELOAD_RESPONSE_EXPIRED_MS:" + iIntValue2 + ' ', null);
    }

    public abstract void b();

    public void c(x xVar, di5.a callback) {
        o.g(callback, "callback");
        aq2.c cVar = this.f319597m;
        cVar.c("handleFetchDoneInternal begin");
        ReentrantLock reentrantLock = this.f319595h;
        reentrantLock.lock();
        try {
            callback.invoke();
            if (xVar != null && xVar.f338774a == 0 && xVar.f338775b == 0) {
                g(a.f319587h);
            } else {
                g(a.f319586g);
            }
            this.f319596i.signalAll();
            reentrantLock.unlock();
            cVar.b("handleFetchDoneInternal end");
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    public final boolean d(x response) {
        o.g(response, "response");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - response.f338778e;
        if (jElapsedRealtime <= this.f319593f) {
            return false;
        }
        m2.j(this.f319591d, "isExpiredResponse expiredMs:" + jElapsedRealtime, null);
        return true;
    }

    public x e() {
        m2.j(this.f319591d, "requestCache state:" + this.f319598n, null);
        this.f319595h.lock();
        this.f319597m.c("requestCache");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (this.f319598n == a.f319584e) {
                m2.j(this.f319591d, "requestCache waiting.", null);
                this.f319596i.await(this.f319592e, TimeUnit.MILLISECONDS);
            }
            this.f319595h.unlock();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (this.f319594g == null) {
                m2.j(this.f319591d, "requestCache hit null, state:" + this.f319598n + " time:" + jElapsedRealtime2, null);
            } else {
                m2.j(this.f319591d, "requestCache hit cache state:" + this.f319598n + " response:" + this.f319594g + " time:" + jElapsedRealtime2, null);
                x xVar = this.f319594g;
                o.d(xVar);
                if (d(xVar)) {
                    g(a.f319585f);
                    return null;
                }
            }
            return this.f319594g;
        } catch (Throwable th6) {
            this.f319595h.unlock();
            throw th6;
        }
    }

    public final void f(l callback) {
        o.g(callback, "callback");
        m2.j(this.f319591d, "requestCacheAsync state:" + this.f319598n, null);
        v.J(null, new b(callback, this));
    }

    public final void g(a aVar) {
        m2.j(this.f319591d, "setLoadingState from " + this.f319598n + " to " + aVar, null);
        this.f319598n = aVar;
    }

    public void h() {
        if (this.f319598n != a.f319583d) {
            m2.j(this.f319591d, "startPreload return for state:" + this.f319598n, null);
            return;
        }
        m2.j(this.f319591d, "startPreload", null);
        this.f319597m.a("startPreload begin");
        this.f319595h.lock();
        try {
            g(a.f319584e);
            b();
            this.f319595h.unlock();
            this.f319597m.c("startPreload end");
        } catch (Throwable th6) {
            this.f319595h.unlock();
            throw th6;
        }
    }

    public void i() {
        m2.j(this.f319591d, "stopPreload state:" + this.f319598n, null);
        this.f319595h.lock();
        try {
            this.f319596i.signalAll();
            this.f319595h.unlock();
            this.f319594g = null;
            g(a.f319583d);
        } catch (Throwable th6) {
            this.f319595h.unlock();
            throw th6;
        }
    }
}
