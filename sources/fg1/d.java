package fg1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import hg1.n0;
import hg1.r0;
import iw1.e0;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.UUID;
import nt0.n8;
import rd5.t0;
import yy0.s1;
import yy0.t1;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: v */
    public static int f228971v = 2;

    /* renamed from: b */
    public String f228973b;

    /* renamed from: c */
    public String f228974c;

    /* renamed from: d */
    public int f228975d;

    /* renamed from: k */
    public e4 f228982k;

    /* renamed from: m */
    public boolean f228984m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f228985n;

    /* renamed from: o */
    public int f228986o;

    /* renamed from: a */
    public int f228972a = 0;

    /* renamed from: e */
    public Boolean f228976e = Boolean.FALSE;

    /* renamed from: f */
    public int f228977f = 0;

    /* renamed from: g */
    public int f228978g = 3;

    /* renamed from: h */
    public boolean f228979h = false;

    /* renamed from: i */
    public boolean f228980i = false;

    /* renamed from: j */
    public String f228981j = UUID.randomUUID().toString();

    /* renamed from: l */
    public boolean f228983l = true;

    /* renamed from: p */
    public boolean f228987p = true;

    /* renamed from: q */
    public final u0 f228988q = new f(this);

    /* renamed from: r */
    public final hg1.h f228989r = new g(this);

    /* renamed from: s */
    public final r0 f228990s = new j(this);

    /* renamed from: t */
    public final n0 f228991t = new k(this);

    /* renamed from: u */
    public final hg1.g f228992u = new l(this);

    public static void a(d dVar) {
        String str = dVar.f228973b;
        String str2 = dVar.f228974c;
        String strA = zf1.l.A(a3.f181960a);
        c.i().h().e();
        m2.e("MicroMsg.BackupPcProcessMgr", "tryConnectFailed thisWifiName:%s, pcWifiName:%s, pcIpAddress:%s, tryCount:%d", strA, str, str2, Integer.valueOf(f228971v));
        if (strA == null || strA.equals("")) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(400L, 1L, 1L, false);
            g0Var.c(13736, 1, str, strA, 0, Integer.valueOf(c.i().j().f228986o));
            c.i().e().f444539a = -1;
            boolean z16 = x8.f182599a;
            c.i().l().g(-1);
            return;
        }
        if (str == null || !str.equals(strA)) {
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.idkeyStat(400L, 2L, 1L, false);
            g0Var2.c(13736, 2, str, strA, 0, Integer.valueOf(c.i().j().f228986o));
            c.i().e().f444539a = -2;
            boolean z17 = x8.f182599a;
            c.i().l().g(-2);
            return;
        }
        if (!zf1.l.E(str2)) {
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.idkeyStat(400L, 3L, 1L, false);
            g0Var3.c(13736, 3, str, strA, 0, Integer.valueOf(c.i().j().f228986o));
            c.i().e().f444539a = -3;
            boolean z18 = x8.f182599a;
            c.i().l().g(-3);
            return;
        }
        int i16 = f228971v;
        if (i16 > 0) {
            f228971v = i16 - 1;
            dVar.l();
            return;
        }
        g0 g0Var4 = g0.INSTANCE;
        g0Var4.idkeyStat(400L, 63L, 1L, false);
        g0Var4.c(13736, 6, str, strA, 0, Integer.valueOf(c.i().j().f228986o));
        c.i().e().f444539a = -5;
        boolean z19 = x8.f182599a;
        c.i().l().g(-5);
    }

    public static void b(d dVar, int i16, int i17) {
        dVar.getClass();
        m2.j("MicroMsg.BackupPcProcessMgr", "newBackup, command[%d]", Integer.valueOf(i16));
        dVar.f228972a = 1;
        if (dVar.j()) {
            c cVarI = c.i();
            synchronized (cVarI) {
                cVarI.f444537e = null;
            }
        }
        c.i().l().f(dVar.i());
        c0 c0VarL = c.i().l();
        c0VarL.getClass();
        m2.j("MicroMsg.BackupPcServer", "clearContinueBackupData.", null);
        c0VarL.f228962c.b(false);
        LinkedList linkedList = c0VarL.f228960a;
        if (linkedList != null) {
            linkedList.clear();
        }
        dVar.f(i16, i17);
        c0 c0VarL2 = c.i().l();
        c0VarL2.getClass();
        x3.h(new y(c0VarL2, new HashSet(c0VarL2.f228963d)));
    }

    public static void c(d dVar, int i16, int i17) {
        dVar.getClass();
        m2.j("MicroMsg.BackupPcProcessMgr", "newRecover, command[%d]", Integer.valueOf(i16));
        dVar.f228972a = 2;
        if (!dVar.j()) {
            c cVarI = c.i();
            synchronized (cVarI) {
                cVarI.f444537e = null;
            }
        }
        c.i().k().d();
        ((t0) t0.f344539d).g(new h(dVar, i16, i17));
        t tVarK = c.i().k();
        tVarK.getClass();
        x3.h(new p(tVarK, new HashSet(tVarK.f229026n)));
        hg1.i.f261357p.b();
    }

    public void d() {
        m2.j("MicroMsg.BackupPcProcessMgr", "backupSendCancelRequest.", null);
        qg1.d dVar = new qg1.d();
        dVar.f336739d = c.i().f444534b;
        try {
            hg1.i.W(dVar.toByteArray(), 5);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupPcProcessMgr", e16, "BackupCancelRequest to buf err.", new Object[0]);
        }
    }

    public void e(int i16) {
        m2.j("MicroMsg.BackupPcProcessMgr", "backupSendCommandRequest cmd:%d", Integer.valueOf(i16));
        if (i16 == 12 || i16 == 16) {
            this.f228981j = UUID.randomUUID().toString();
        }
        qg1.e eVar = new qg1.e();
        eVar.f336744d = i16;
        if (i16 == 9) {
            eVar.f336745e = this.f228985n;
        }
        try {
            hg1.i.W(eVar.toByteArray(), 17);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupPcProcessMgr", e16, "BackupCommandRequest to buf err.", new Object[0]);
        }
    }

    public void f(int i16, int i17) {
        m2.j("MicroMsg.BackupPcProcessMgr", "backupSendCommandResponse cmd:%d", Integer.valueOf(i16));
        qg1.f fVar = new qg1.f();
        fVar.f336752d = i16;
        try {
            hg1.i.X(fVar.toByteArray(), 18, i17);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupPcProcessMgr", e16, "BackupCommandResponse to buf err.", new Object[0]);
        }
    }

    public int g() {
        if (!i()) {
            kotlin.jvm.internal.o.g(5, "value");
            int i16 = t1.f440489a;
            new s1().toString();
            rg1.b.f345612a.a(5, 1, this.f228981j);
        }
        return i() ? 12 : 2;
    }

    public void h() {
        m2.j("MicroMsg.BackupPcProcessMgr", "mgr finish", null);
        int i16 = 0;
        this.f228977f = 0;
        this.f228980i = false;
        this.f228979h = false;
        this.f228978g = 0;
        c cVarI = c.i();
        synchronized (cVarI) {
            cVarI.f444537e = null;
        }
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_BACKUP_PC_RECOVERING_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        r2VarQ.x(y2Var, bool);
        n8.b().q().x(y2.USERINFO_BACKUP_PC_BACKUPING_BOOLEAN, bool);
        rg1.b bVar = rg1.b.f345612a;
        int i17 = this.f228972a;
        if (1 == i17 || 3 == i17) {
            i16 = 5;
        } else if (2 == i17 || 4 == i17) {
            i16 = 6;
        }
        bVar.a(i16, 3, this.f228981j);
    }

    public boolean i() {
        return this.f228976e.booleanValue();
    }

    public boolean j() {
        int i16 = this.f228978g;
        return i16 == 100 || i16 == 101;
    }

    public void k() {
        m2.s("MicroMsg.BackupPcProcessMgr", "notify migrate pause", null);
        hg1.i.f261357p.f261431j += System.currentTimeMillis();
        m2.j("MicroMsg.BackupSpeedCalculator", "pauseTick", null);
        c.i().e().f444539a = -25;
        boolean z16 = x8.f182599a;
        c.i().l().g(-25);
        rg1.b bVar = rg1.b.f345612a;
        int i16 = this.f228972a;
        bVar.a((1 == i16 || 3 == i16) ? 5 : (2 == i16 || 4 == i16) ? 6 : 0, 4, this.f228981j);
    }

    public final void l() {
        m2.j("MicroMsg.BackupPcProcessMgr", "tryConnect, isNewBackup = " + this.f228987p, null);
        if (this.f228987p) {
            rg1.b.c(rg1.b.f345612a, 1, 0, null, null, null, null, null, null, 252, null);
        }
        ag1.g gVarH = c.i().h();
        String str = this.f228974c;
        int i16 = this.f228975d;
        gVarH.f3015a.set(2);
        gVarH.f3016b = str;
        gVarH.f3017c = i16;
        dh0.b.f211484a = new ag1.a(gVarH);
        hg1.i.O();
        hg1.i.L(1, this.f228988q);
        hg1.a aVar = new hg1.a(c.i().f444535c, c.i().f444536d, zf1.f.f444531h, c.i().f444534b, 0, 1, false);
        aVar.g0(true, true, true, false, false, true);
        aVar.f261304u.f336881m = 1;
        aVar.P();
        m2.j("MicroMsg.BackupPcProcessMgr", "tryConnect start backupConnectTimerHandler.", null);
        if (this.f228982k == null) {
            this.f228982k = new e4(new e(this), false);
        }
        long jSa = ((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(iw1.d0.clicfg_android_backup_connect_overtime_and, 30) * 1000;
        this.f228982k.c(jSa, jSa);
    }
}
