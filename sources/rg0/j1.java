package rg0;

import android.app.Application;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.Executor;
import nt0.mc;

/* loaded from: classes11.dex */
public final class j1 {

    /* renamed from: m */
    public static j1 f345511m;

    /* renamed from: a */
    public final z1 f345513a;

    /* renamed from: b */
    public final x3 f345514b;

    /* renamed from: c */
    public final mc f345515c;

    /* renamed from: d */
    public b0 f345516d;

    /* renamed from: e */
    public m f345517e;

    /* renamed from: f */
    public y f345518f;

    /* renamed from: j */
    public final boolean f345522j;

    /* renamed from: l */
    public static final String[] f345510l = {":appbrand0", ":appbrand1", ":appbrand2", ":appbrand3", ":appbrand4"};

    /* renamed from: n */
    public static final p1 f345512n = new p1();

    /* renamed from: g */
    public final v55.n0 f345519g = new v55.n0(new j1$$a());

    /* renamed from: h */
    public final n1 f345520h = new n1(null);

    /* renamed from: i */
    public final w f345521i = new w();

    /* renamed from: k */
    public volatile boolean f345523k = false;

    public j1(vg0.c cVar) {
        z1 z1Var;
        this.f345515c = null;
        synchronized (z1.class) {
            if (z1.f345599j != null) {
                c2.a("MicroMsg.MMSkeleton", "Kernel not null, has initialized.", new Object[0]);
                z1Var = z1.f345599j;
            } else {
                c2.a("MicroMsg.MMSkeleton", "Initialize skeleton, create whole world.", new Object[0]);
                z1 z1Var2 = new z1(cVar);
                z1.f345599j = z1Var2;
                z1Var = z1Var2;
            }
        }
        this.f345513a = z1Var;
        boolean zA = ((vg0.c) z1Var.b().a()).a();
        this.f345522j = zA;
        if (zA) {
            this.f345515c = new mc();
            x3 x3Var = new x3(ot4.a.a("worker"));
            this.f345514b = x3Var;
            x3Var.j(new k1(this));
        }
    }

    public static boolean a() {
        m mVar;
        if (a3.q() && (mVar = i().f345517e) != null && mVar.m()) {
            return mVar.f345557o;
        }
        return false;
    }

    public static m b() {
        nh5.a.d("mCoreAccount not initialized!", i().f345517e);
        return i().f345517e;
    }

    public static com.tencent.mm.modelbase.s1 d() {
        i();
        return n().f345592b;
    }

    public static x3 e() {
        nh5.a.g(null, i().f345522j);
        return i().f345514b;
    }

    public static mc f() {
        nh5.a.g(null, i().f345522j);
        return i().f345515c;
    }

    public static synchronized void g(vg0.c cVar) {
        j1 j1Var = f345511m;
        if (j1Var != null) {
            vg0.c cVar2 = (vg0.c) j1Var.f345513a.b().a();
            Application application = cVar.f381490c;
            cVar2.f381493f = cVar.f381493f;
            cVar2.f381490c = application;
            m2.j("MicroMsg.MMKernel", "Kernel not null, has initialized.", null);
            return;
        }
        c2.f345477b = new l1();
        m2.j("MicroMsg.MMKernel", "Initialize kernel, create whole WeChat world.", null);
        f345511m = new j1(cVar);
        m2.j("MicroMsg.MMKernel", "[+] Call post initialized callbacks now.", null);
        f345512n.u();
    }

    public static boolean h() {
        return f345511m != null;
    }

    public static j1 i() {
        nh5.a.d("Kernel not initialized by MMApplication!", f345511m);
        return f345511m;
    }

    public static boolean j() {
        m mVar = i().f345517e;
        if (mVar != null) {
            return mVar.f345557o;
        }
        return false;
    }

    public static y n() {
        nh5.a.d("mCoreNetwork not initialized!", i().f345518f);
        return i().f345518f;
    }

    public static z o() {
        z zVar = i().f345513a.f345600a;
        nh5.a.d("mCorePlugins not initialized!", zVar);
        nh5.a.d("mCorePlugins not initialized!", zVar);
        z zVar2 = i().f345513a.f345600a;
        nh5.a.d("mCorePlugins not initialized!", zVar2);
        return zVar2;
    }

    public static a0 p() {
        nh5.a.d("mCoreProcess not initialized!", i().f345513a.b());
        return i().f345513a.b();
    }

    public static void q(Class cls, wg0.a aVar) {
        i();
        z zVarO = o();
        zVarO.f345598a.a(cls, new wg0.f(aVar));
    }

    public static wg0.a s(Class cls) {
        i();
        wg0.a aVarB = o().f345598a.b(cls);
        if (aVarB != null) {
            return aVarB;
        }
        nh5.a.d("Skeleton not initialized!", z1.f345599j);
        Application application = z1.f345599j.b().a().f381490c;
        return null;
    }

    public static nu4.d t() {
        return (nu4.d) i().f345519g.b();
    }

    public static b0 u() {
        nh5.a.d("mCoreStorage not initialized!", i().f345516d);
        return i().f345516d;
    }

    public void c(sg0.x xVar) {
        z1 z1Var = this.f345513a;
        z1Var.a(z1Var.f345608i, xVar);
    }

    public void k(int i16) {
        m mVarB = b();
        mVarB.getClass();
        if ((i16 != 0) && l.a(m.f345538u) == i16 && mVarB.m()) {
            m2.s("MMKernel.CoreAccount", "loginUin, uin not changed, return :%d", Integer.valueOf(i16));
            return;
        }
        synchronized (mVarB.f345545c) {
            l.b(m.f345538u, i16);
            mVarB.z();
            mVarB.f345555m = SystemClock.elapsedRealtime();
            mVarB.q(true);
        }
    }

    public void l(String str) {
        String strA = rj.v.a(this.f345517e.h());
        boolean z16 = x8.f182599a;
        m2.s("MicroMsg.MMKernel", "logoutAccount uin:%s info:%s stack:%s", strA, str, new c4());
        m.f345539v = c4.b(true) + str;
        this.f345517e.l().a((long) this.f345517e.h());
        r();
        this.f345517e.getClass();
        l.b(m.f345538u, 0);
        m.f345537t = false;
    }

    public void m(sg0.x xVar) {
        z1 z1Var = this.f345513a;
        z1Var.a(z1Var.f345607h, xVar);
    }

    public void r() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object[] objArr = new Object[1];
        m mVar = this.f345517e;
        String strA = mVar != null ? rj.v.a(mVar.h()) : "-1";
        objArr[0] = strA;
        m2.s("MicroMsg.MMKernel", "release uin:%s ", objArr);
        com.tencent.mm.modelbase.s1 s1Var = this.f345518f.f345592b;
        if (s1Var != null) {
            s1Var.t();
        }
        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
        synchronized (t0Var) {
            if (t0Var.f344541a.compareAndSet(false, true)) {
                Iterator it = ee5.b.f220768e.values().iterator();
                while (it.hasNext()) {
                    ((ee5.b) it.next()).f220771b.g();
                }
                ee5.b.f220768e.clear();
                ce5.l lVar = t0Var.f344543c;
                ce5.f fVar = lVar.f23289a;
                if (fVar.f23275d.compareAndSet(false, true)) {
                    fVar.e();
                }
                ce5.j jVar = lVar.f23290b;
                if (jVar.f23275d.compareAndSet(false, true)) {
                    jVar.d();
                }
                ce5.q qVar = lVar.f23291c;
                if (qVar.f23275d.compareAndSet(false, true)) {
                    qVar.d();
                }
                rd5.o.f344523c.i("PoolAdapter", "[shutdown]", new Object[0]);
                Iterator it5 = yd5.k.f435037a.values().iterator();
                while (it5.hasNext()) {
                    ((yd5.j) it5.next()).j();
                }
                Iterator it6 = yd5.d.f435021c.values().iterator();
                while (it6.hasNext()) {
                    Handler handler = (Handler) ((WeakReference) it6.next()).get();
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                }
                rd5.o.f344521a.shutdown();
            }
        }
        wd5.g.f391266a.j();
        if (((rd5.t0) rd5.t0.f344539d).f344542b.f344483f) {
            try {
                Executor executor = rd5.u.f344544a;
                ge5.a aVar = new ge5.a(AsyncTask.class, "THREAD_POOL_EXECUTOR");
                synchronized (aVar) {
                    aVar.c(null, executor, false);
                }
            } catch (Exception e16) {
                rd5.o.f344523c.e("ThreadModuleBoot", e16.toString(), new Object[0]);
            }
            rd5.u.f344544a = null;
        }
        x3 x3Var = this.f345514b;
        if (x3Var != null) {
            m1 m1Var = new m1(this);
            Long lValueOf = Long.valueOf(Thread.currentThread().getId());
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.MMHandlerThread", "syncReset tid[%d] stack:%s", lValueOf, new c4());
            nh5.a.g("syncReset should in mainThread", x3.e());
            long id6 = x3Var.f182588a.getId();
            byte[] bArr = new byte[0];
            s3 s3Var = new s3(x3Var, m1Var, x3Var.f182590c, bArr);
            synchronized (bArr) {
                int iG = x3Var.g(s3Var);
                long id7 = x3Var.f182588a.getId();
                m2.j("MicroMsg.MMHandlerThread", "syncReset postAtFrontOfWorker ret[%d], oldTid[%d], curTid[%d]", Integer.valueOf(iG), Long.valueOf(id6), Long.valueOf(id7));
                if (iG == 0 && id6 == id7) {
                    try {
                        bArr.wait();
                    } catch (Exception e17) {
                        e17.getMessage();
                    }
                }
            }
        }
        m2.j("MicroMsg.MMKernel", "release uin:%s finish!!! cost:%sms", strA, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
