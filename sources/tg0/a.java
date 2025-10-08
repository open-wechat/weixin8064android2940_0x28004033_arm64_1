package tg0;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.legacy.app.i;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ol.j;
import rd5.t0;
import rg0.c2;
import rg0.j1;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: b */
    public static long f364315b;

    /* renamed from: c */
    public static long f364316c;

    /* renamed from: a */
    public b f364317a;

    public static final void a(String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            c2.a("MMSkeleton.Boot", str, new Object[0]);
        } else {
            c2.a("MMSkeleton.Boot", str, objArr);
        }
    }

    public void b(vg0.b bVar) {
        a("boot execute extension... ", new Object[0]);
        ((h) this.f364317a).getClass();
        a("startup final step, account initialize... for parallels", new Object[0]);
        if (bVar.a() && j1.b().m()) {
            j1.b().x(false);
        }
        boolean z16 = bVar.a() && j1.b().m();
        if (!j1.a()) {
            n0.k(false);
        }
        j jVar = j.f320412g;
        ol.c cVar = ol.c.Now;
        if (jVar.f320418f.compareAndSet(false, true)) {
            m2.j("MicroMsg.FirstScreenArrangement", "initialize pending plugins from %s", cVar);
            g gVar = g.f364319g;
            gVar.getClass();
            int[] iArr = ol.a.f320369a;
            c2.b("initializePendingPlugins");
            if (gVar.f364322f.compareAndSet(false, true)) {
                m2.j("MicroMsg.CallbacksProxy", "initialize pending plugins.", null);
                c2.b("configureAndExecutePendingPlugins");
                c2.b("configureAndExecutePendingPlugins done");
                gVar.f364321e = true;
                if (((vg0.c) j1.p().a()).a()) {
                    if (j1.b().m()) {
                        c2.b("preloadServicesWithAsyncModeOnDemand-before_firstscreen");
                        n0.e(false, false);
                    }
                    j1.b().b();
                }
                c2.b("initializePendingPlugins done");
            }
            synchronized (jVar) {
                jVar.f320415c = true;
                jVar.b();
            }
        }
        if (z16) {
            j1.b().D();
        }
        int[] iArr2 = ol.a.f320369a;
        c2.b("afterAccountInit");
    }

    public void c() {
        f364316c = SystemClock.elapsedRealtime();
        a("hello WeChat.", new Object[0]);
        com.tencent.mm.legacy.app.j jVar = (com.tencent.mm.legacy.app.j) this.f364317a;
        jVar.getClass();
        if (a3.s()) {
            Context context = a3.f181960a;
            try {
                WakerLock[] wakerLockArr = CoreService.f60327w;
                if (wakerLockArr[0] == null) {
                    synchronized (wakerLockArr) {
                        if (wakerLockArr[0] == null) {
                            wakerLockArr[0] = new WakerLock(context, "push_wake");
                        }
                    }
                }
                wakerLockArr[0].lock(300000L);
            } catch (Throwable th6) {
                m2.n("MicroMsg.CoreService", th6, "[-] Fail to call tryToAvoidHibernating().", new Object[0]);
            }
        }
        int[] iArr = ol.a.f320369a;
        c2.b("helloWeChat");
        ((t0) t0.f344539d).j(new i(jVar), a3.q() ? 180000L : 360000L);
    }
}
