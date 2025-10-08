package fg1;

import android.database.Cursor;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import nt0.n8;
import rd5.t0;

/* loaded from: classes14.dex */
public class t implements zf1.e {

    /* renamed from: w */
    public static boolean f229017w;

    /* renamed from: x */
    public static boolean f229018x;

    /* renamed from: d */
    public ag1.x f229019d;

    /* renamed from: m */
    public LinkedList f229025m;

    /* renamed from: o */
    public zf1.b f229027o;

    /* renamed from: e */
    public long f229020e = 0;

    /* renamed from: f */
    public long f229021f = 0;

    /* renamed from: g */
    public final Object f229022g = new Object();

    /* renamed from: h */
    public boolean f229023h = false;

    /* renamed from: i */
    public LinkedList f229024i = new LinkedList();

    /* renamed from: n */
    public final Set f229026n = new HashSet();

    /* renamed from: p */
    public final HashSet f229028p = new HashSet();

    /* renamed from: q */
    public long f229029q = 0;

    /* renamed from: r */
    public long f229030r = 0;

    /* renamed from: s */
    public long f229031s = 0;

    /* renamed from: t */
    public boolean f229032t = false;

    /* renamed from: u */
    public boolean f229033u = false;

    /* renamed from: v */
    public final hg1.h f229034v = new o(this);

    @Override // zf1.e
    public void D(int i16) {
        x3.h(new q(this, new HashSet(this.f229026n), i16));
        if (this.f229027o != null) {
            x3.h(new r(this, i16));
        }
    }

    @Override // zf1.e
    public void H() {
        ((t0) t0.f344539d).g(new s(this));
        StringBuilder sb6 = new StringBuilder("onMergeFinish = ");
        long j16 = this.f229030r;
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis() - j16);
        m2.j("MicroMsg.BackupPcRecoverServer", sb6.toString(), null);
        ql3.f.INSTANCE.c(21019, 0, Long.valueOf(this.f229021f), 696, "PC-onMergeFinish", "true", Long.valueOf(System.currentTimeMillis() - this.f229030r));
        rg1.b.f345612a.b(7, 5, c.o().f228981j, Long.valueOf(System.currentTimeMillis() - this.f229030r), Long.valueOf(this.f229021f), 1);
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(400L, 27L, 1L, false);
        g0Var.idkeyStat(400L, 28L, (System.currentTimeMillis() - this.f229030r) / 1000, false);
        hg1.i.c0(12);
        hg1.i.e0();
        hg1.i.f0();
    }

    public void a(int i16, int i17) {
        long j16 = this.f229029q;
        long jCurrentTimeMillis = 0;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - j16;
        }
        long j17 = jCurrentTimeMillis / 1000;
        g0.INSTANCE.c(i16, Integer.valueOf(i17), Long.valueOf(this.f229020e / 1024), Long.valueOf(j17), 2, Integer.valueOf(c.i().j().f228986o));
        m2.j("MicroMsg.BackupPcRecoverServer", "backupPcServerKvStat kvNum[%d], errcode[%d], backupDataSize[%d kb], recoverCostTime[%d s]", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(this.f229020e / 1024), Long.valueOf(j17));
    }

    public void b(boolean z16, boolean z17, int i16) {
        m2.j("MicroMsg.BackupPcRecoverServer", "cancel isSelf[%b], needClearContinueRecoverData[%b], caller:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), c4.a());
        boolean z18 = true;
        f229017w = true;
        if (!z16) {
            c.i().j().d();
        }
        synchronized (this.f229022g) {
            this.f229023h = true;
            ag1.x xVar = this.f229019d;
            if (xVar != null && xVar.f3108c) {
                xVar.d(z17, i16);
                z18 = false;
            }
            this.f229019d = null;
        }
        if (z18 && i16 != 0) {
            c.i().e().f444539a = i16;
            boolean z19 = x8.f182599a;
            D(i16);
        }
        if (z17) {
            ((t0) t0.f344539d).g(new m(this));
        }
        hg1.i.e0();
        hg1.i.f0();
        hg1.i.d0();
        c.i().g();
    }

    public void c() {
        m2.j("MicroMsg.BackupPcRecoverServer", "clearContinueRecoverData", null);
        this.f229028p.clear();
        if (zf1.l.f444561a) {
            return;
        }
        zf1.l.l(zf1.l.p());
    }

    public void d() {
        m2.j("MicroMsg.BackupPcRecoverServer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        this.f229033u = false;
        f229017w = false;
        f229018x = false;
        hg1.i.f261353i = this.f229034v;
        this.f229020e = 0L;
        this.f229021f = 0L;
        this.f229023h = false;
        this.f229032t = false;
        this.f229028p.clear();
    }

    public boolean e() {
        return n8.b().i().G0();
    }

    public final void f(int i16, int i17, long j16) {
        qg1.r rVar = new qg1.r();
        rVar.f336828d = c.i().f444534b;
        rVar.f336831g = i16;
        rVar.f336834m = zf1.l.s(j16);
        try {
            m2.j("MicroMsg.BackupPcRecoverServer", "send start resp, status[%d]", Integer.valueOf(i16));
            hg1.i.X(rVar.toByteArray(), 4, i17);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupPcRecoverServer", e16, "buf to BackupStartRequest err.", new Object[0]);
        }
    }

    public final void g(String str, int i16, int i17, int i18, int i19, int i26) {
        qg1.b0 b0Var = new qg1.b0();
        b0Var.f336720d = str;
        b0Var.f336721e = i16;
        b0Var.f336722f = i17;
        b0Var.f336723g = i18;
        b0Var.f336724h = i19;
        try {
            hg1.i.X(b0Var.toByteArray(), 7, i26);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupPcRecoverServer", e16, "sendResp", new Object[0]);
        }
    }

    public void h() {
        int size;
        synchronized (this.f229022g) {
            ag1.x xVar = this.f229019d;
            if (xVar != null && xVar.f3108c) {
                m2.e("MicroMsg.BackupPcRecoverServer", "startMerge hasStartMerge, return.", null);
                return;
            }
            if (xVar != null) {
                xVar.d(false, 0);
            }
            HashSet hashSet = this.f229028p;
            if (hashSet == null || hashSet.size() <= 0) {
                Cursor cursorA = n8.b().i().f183655d.a("SELECT COUNT(DISTINCT sessionName) FROM BackupRecoverMsgListDataId ", null, 0);
                int i16 = cursorA.moveToLast() ? cursorA.getInt(0) : 0;
                cursorA.close();
                size = i16;
            } else {
                size = this.f229028p.size();
            }
            c.i().e().b(26, 1, size);
            D(26);
            if (this.f229025m == null) {
                this.f229025m = new LinkedList();
            }
            ig1.f.f().c();
            boolean z16 = x8.f182599a;
            this.f229030r = System.currentTimeMillis();
            ig1.f.f().c();
            ag1.x xVar2 = new ag1.x(c.i(), 1, this, size, this.f229032t, this.f229024i, this.f229025m);
            this.f229019d = xVar2;
            xVar2.g(false);
            g0.INSTANCE.idkeyStat(400L, 24L, 1L, false);
        }
    }
}
