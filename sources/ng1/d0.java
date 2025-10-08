package ng1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import qg1.e0;
import rd5.t0;
import wq4.gc;
import wq4.hc;

/* loaded from: classes14.dex */
public class d0 implements v0 {

    /* renamed from: d */
    public List f311062d;

    /* renamed from: e */
    public List f311063e;

    /* renamed from: n */
    public u0 f311069n;

    /* renamed from: o */
    public s f311070o;

    /* renamed from: s */
    public long f311074s;

    /* renamed from: t */
    public long f311075t;

    /* renamed from: u */
    public int f311076u;

    /* renamed from: f */
    public final Object f311064f = new Object();

    /* renamed from: g */
    public boolean f311065g = false;

    /* renamed from: h */
    public boolean f311066h = false;

    /* renamed from: i */
    public final HashSet f311067i = new HashSet();

    /* renamed from: m */
    public boolean f311068m = false;

    /* renamed from: p */
    public int f311071p = 0;

    /* renamed from: q */
    public boolean f311072q = false;

    /* renamed from: r */
    public boolean f311073r = false;

    /* renamed from: v */
    public int f311077v = 0;

    public static void a(d0 d0Var) {
        d0Var.getClass();
        w6.f(kg1.a.b());
        z zVar = new z(d0Var);
        d0Var.f311069n = zVar;
        hg1.i.L(7, zVar);
        for (qg1.w wVar : d0Var.f311063e) {
            if (d0Var.f311065g && !d0Var.f311066h) {
                m2.j("MicroMsg.RecoverPCServer", "hit pause", null);
                synchronized (d0Var.f311064f) {
                    try {
                        d0Var.f311064f.wait();
                    } catch (InterruptedException e16) {
                        m2.n("MicroMsg.RecoverPCServer", e16, "", new Object[0]);
                    }
                }
            }
            if (d0Var.f311066h) {
                m2.j("MicroMsg.RecoverPCServer", "backupImp canceled", null);
                return;
            }
            og1.d dVar = new og1.d(kg1.a.b(), wVar.f336866d, 2, wVar.f336867e, d0Var, a.h().f444538f);
            synchronized (d0Var.f311064f) {
                dVar.P();
                d0Var.f311067i.add(wVar.f336866d);
                m2.j("MicroMsg.RecoverPCServer", "media recoverImp now: size:%d", Integer.valueOf(d0Var.f311067i.size()));
                if (d0Var.f311067i.size() > 10) {
                    try {
                        d0Var.f311064f.wait();
                    } catch (InterruptedException e17) {
                        m2.n("MicroMsg.RecoverPCServer", e17, "", new Object[0]);
                    }
                }
            }
        }
        for (qg1.w wVar2 : d0Var.f311062d) {
            if (d0Var.f311065g && !d0Var.f311066h) {
                m2.j("MicroMsg.RecoverPCServer", "hit pause", null);
                synchronized (d0Var.f311064f) {
                    try {
                        d0Var.f311064f.wait();
                    } catch (InterruptedException e18) {
                        m2.n("MicroMsg.RecoverPCServer", e18, "", new Object[0]);
                    }
                }
            }
            if (d0Var.f311066h) {
                m2.j("MicroMsg.RecoverPCServer", "backupImp canceled", null);
                return;
            }
            og1.d dVar2 = new og1.d(kg1.a.b(), wVar2.f336866d, 1, wVar2.f336867e, d0Var, a.h().f444538f);
            synchronized (d0Var.f311064f) {
                dVar2.P();
                d0Var.f311067i.add(wVar2.f336866d);
                m2.j("MicroMsg.RecoverPCServer", "digest recoverImp now: size:%d", Integer.valueOf(d0Var.f311067i.size()));
                if (d0Var.f311067i.size() > 10) {
                    try {
                        d0Var.f311064f.wait();
                    } catch (InterruptedException e19) {
                        m2.n("MicroMsg.RecoverPCServer", e19, "", new Object[0]);
                    }
                }
            }
        }
        d0Var.f311068m = true;
        m2.j("MicroMsg.RecoverPCServer", "send RestoreData req finish", null);
        d0Var.d();
    }

    public static int b(d0 d0Var, String str, HashMap map, lg1.c cVar, HashSet hashSet) throws Throwable {
        d0Var.getClass();
        System.currentTimeMillis();
        byte[] bArrO = w6.O(str, 0, -1);
        try {
            hc hcVar = (hc) new hc().parseFrom(bArrO);
            Iterator it = hcVar.f400722e.iterator();
            while (it.hasNext()) {
                gc gcVar = (gc) it.next();
                if (d0Var.f311065g && !d0Var.f311066h) {
                    synchronized (d0Var.f311064f) {
                        try {
                            d0Var.f311064f.wait();
                        } catch (InterruptedException e16) {
                            m2.n("MicroMsg.RecoverPCServer", e16, "", new Object[0]);
                        }
                    }
                }
                if (d0Var.f311066h) {
                    m2.j("MicroMsg.RecoverPCServer", "backupImp canceled", null);
                    return -1;
                }
                try {
                    mg1.m.b(gcVar, map, hashSet, null);
                    int i16 = d0Var.f311077v + 1;
                    d0Var.f311077v = i16;
                    if (i16 % 100 == 0) {
                        d0Var.e();
                    }
                } catch (Exception e17) {
                    m2.e("MicroMsg.RecoverPCServer", "readFromSdcard err:" + e17.toString(), null);
                    m2.n("MicroMsg.RecoverPCServer", e17, "", new Object[0]);
                }
                int i17 = gcVar.f399767d;
                cVar.getClass();
                boolean z16 = x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - cVar.f298077b > 10000) {
                    cVar.b();
                    cVar.a();
                    cVar.f298077b = jCurrentTimeMillis;
                }
            }
            boolean z17 = x8.f182599a;
            System.currentTimeMillis();
            System.currentTimeMillis();
            return hcVar.f400722e.size();
        } catch (Exception e18) {
            Object[] objArr = new Object[3];
            objArr[0] = str;
            objArr[1] = e18;
            objArr[2] = Integer.valueOf(bArrO == null ? 0 : bArrO.length);
            m2.e("MicroMsg.RecoverPCServer", "read mmPath errr %s, %s, len:%d", objArr);
            m2.n("MicroMsg.RecoverPCServer", e18, "", new Object[0]);
            return 0;
        }
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        s sVar;
        int i16;
        long j18 = this.f311075t + j16;
        this.f311075t = j18;
        long j19 = this.f311074s;
        int i17 = j19 == 0 ? 0 : (int) ((j18 * 100) / j19);
        if (i17 > this.f311076u) {
            this.f311076u = i17;
            int i18 = og1.d.D;
            m2.j("MicroMsg.BakSceneRestoreData", "setProgress %d", Integer.valueOf(i17));
            og1.d.D = i17;
        }
        if (this.f311065g || this.f311066h || (sVar = this.f311070o) == null || (i16 = this.f311076u) < 0 || i16 > 100) {
            return;
        }
        sVar.D1(i16);
    }

    public void c() {
        m2.j("MicroMsg.RecoverPCServer", "cancel", null);
        this.f311066h = true;
        synchronized (this.f311064f) {
            this.f311064f.notifyAll();
        }
        hg1.i.V(7, this.f311069n);
        this.f311070o = null;
        this.f311072q = false;
        this.f311073r = false;
        this.f311071p = 0;
        this.f311076u = 0;
    }

    public final void d() {
        if (!this.f311068m || this.f311066h) {
            return;
        }
        synchronized (this.f311064f) {
            if (this.f311067i.isEmpty()) {
                if (this.f311066h) {
                    return;
                }
                this.f311072q = true;
                this.f311076u = 0;
                a.h().k().f311128q = 6;
                a.h().k().f311129r = 5;
                s sVar = this.f311070o;
                if (sVar != null) {
                    sVar.x4();
                } else {
                    m2.j("MicroMsg.RecoverPCServer", "operatorCallback is null", null);
                }
                hg1.i.V(7, this.f311069n);
                f(0, 0);
                u.f();
                m2.j("MicroMsg.RecoverPCServer", "checkRecover publicRestAccUinEven", null);
            }
        }
    }

    public void e() {
        System.gc();
        long jFreeMemory = Runtime.getRuntime().freeMemory() / 1000;
        long j16 = Runtime.getRuntime().totalMemory() / 1000;
        m2.j("MicroMsg.RecoverPCServer", "memoryInfo avail/total, dalvik[%dk, %dk, user:%dk], recoverCnt:%d", Long.valueOf(jFreeMemory), Long.valueOf(j16), Long.valueOf(j16 - jFreeMemory), Integer.valueOf(this.f311077v));
    }

    public final void f(int i16, int i17) {
        s sVar;
        int i18 = (int) (i16 == 0 ? 0L : (i16 * 100) / i17);
        if (!(i16 == 0 && i17 == 0) && i18 <= this.f311071p) {
            return;
        }
        this.f311071p = i18;
        if (!this.f311065g && !this.f311066h && (sVar = this.f311070o) != null && i18 >= 0 && i18 <= 100) {
            sVar.j0(i18);
        }
        e0 e0Var = new e0();
        e0Var.f336746d = 13;
        e0Var.f336748f = 0;
        e0Var.f336749g = this.f311071p;
        try {
            m2.j("MicroMsg.RecoverPCServer", "send progress cmd, progress :%d", Integer.valueOf(i18));
            hg1.i.W(e0Var.toByteArray(), 3);
        } catch (IOException e16) {
            m2.n("MicroMsg.RecoverPCServer", e16, "", new Object[0]);
            m2.e("MicroMsg.RecoverPCServer", "buf to PacketCommandRequest err", null);
        }
    }

    public void g(qg1.u uVar) {
        this.f311077v = 0;
        if (this.f311063e.size() < uVar.f336857g || this.f311062d.size() < uVar.f336856f) {
            hg1.i.L(3, new y(this));
            m2.j("MicroMsg.RecoverPCServer", "send restore info cmd", null);
            new og1.b(2).P();
        } else {
            m2.j("MicroMsg.RecoverPCServer", "startRecover start directly", null);
            ((t0) t0.f344539d).g(new w(this));
        }
    }
}
