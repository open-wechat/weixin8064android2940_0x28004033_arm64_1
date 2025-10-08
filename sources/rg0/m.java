package rg0;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.app.f6;
import com.tencent.mm.app.g6;
import com.tencent.mm.autogen.mmdata.rpt.DeviceIdChangeStatStruct;
import com.tencent.mm.modelbase.q3;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import nt0.i8;
import nt0.p8;
import tq4.fg;
import tq4.lf;
import tq4.pf;

/* loaded from: classes10.dex */
public final class m {

    /* renamed from: s */
    public static boolean f345536s = true;

    /* renamed from: t */
    public static boolean f345537t;

    /* renamed from: x */
    public static boolean f345541x;

    /* renamed from: a */
    public final sg0.u f345543a;

    /* renamed from: b */
    public q3 f345544b;

    /* renamed from: e */
    public nt0.b f345547e;

    /* renamed from: f */
    public m0 f345548f;

    /* renamed from: g */
    public final b f345549g;

    /* renamed from: k */
    public int f345553k;

    /* renamed from: m */
    public long f345555m;

    /* renamed from: u */
    public static final l f345538u = new l();

    /* renamed from: v */
    public static String f345539v = "NoResetUinStack";

    /* renamed from: w */
    public static String f345540w = null;

    /* renamed from: y */
    public static int f345542y = -1;

    /* renamed from: c */
    public final byte[] f345545c = new byte[0];

    /* renamed from: d */
    public volatile String f345546d = null;

    /* renamed from: h */
    public boolean f345550h = false;

    /* renamed from: i */
    public boolean f345551i = false;

    /* renamed from: j */
    public int f345552j = 0;

    /* renamed from: l */
    public final List f345554l = new LinkedList();

    /* renamed from: n */
    public volatile k f345556n = k.NotReady;

    /* renamed from: o */
    public volatile boolean f345557o = false;

    /* renamed from: p */
    public volatile boolean f345558p = false;

    /* renamed from: q */
    public String f345559q = "";

    /* renamed from: r */
    public final Map f345560r = new HashMap();

    public m(sg0.u uVar) {
        nh5.a.d(null, f345538u);
        j1.i();
        f345536s = x8.q1((Integer) j1.u().f345454a.a(17)) != 0;
        fg.f366597a = new p8(pf.f366649a ? 763 : 702);
        this.f345543a = uVar;
        this.f345549g = new b();
    }

    public static void B(int i16) {
        int i17 = f345542y;
        if (i17 == -1 || i17 != i16) {
            f345542y = i16;
            w().edit().putInt("notification.user.state", i16).commit();
            m2.j("MMKernel.CoreAccount", "[NOTIFICATION SETTINGS]save UserStatus: %d", Integer.valueOf(i16));
        }
    }

    public static void F() {
        String strA;
        Object[] objArr = new Object[2];
        j1.i();
        if (j1.b() != null) {
            j1.i();
            strA = rj.v.a(j1.b().h());
        } else {
            strA = "-1";
        }
        objArr[0] = strA;
        objArr[1] = Boolean.valueOf(j1.b().m());
        m2.s("MMKernel.CoreAccount", " UN HOLD ACCOUNT! uin:%s init:%b", objArr);
        f345536s = false;
        j1.i();
        j1.u().f345454a.f(17, 0);
    }

    public static String e() {
        j1.i();
        if (x8.K0(j1.b().f345559q)) {
            j1.i();
            j1.b().f345559q = vn.w0.k() + "_" + System.currentTimeMillis();
        }
        j1.i();
        return j1.b().f345559q;
    }

    public static int f(String str) {
        int iIntValue;
        j1.i();
        if (((HashMap) j1.b().f345560r).get(str) == null) {
            iIntValue = 0;
        } else {
            j1.i();
            iIntValue = ((Integer) ((HashMap) j1.b().f345560r).get(str)).intValue();
        }
        int iI1 = (int) x8.i1();
        if (iIntValue == 0) {
            j1.i();
            ((HashMap) j1.b().f345560r).put(str, Integer.valueOf(iI1));
            return iIntValue;
        }
        int i16 = iI1 - iIntValue;
        j1.i();
        ((HashMap) j1.b().f345560r).put(str, Integer.valueOf(iI1));
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    public static int g() {
        r4 r4VarH = r4.H("system_config_prefs");
        return !r4VarH.i("has_uin_timely", false) ? i() : r4VarH.n("default_uin_timely", 0);
    }

    public static int i() {
        Integer numValueOf = Integer.valueOf(a3.f181960a.getSharedPreferences("system_config_prefs", 4).getInt("default_uin", 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = Integer.valueOf(r4.H("system_config_prefs").n("default_uin", 0));
            if (numValueOf.intValue() != 0) {
                ql3.f.INSTANCE.idkeyStat(148L, 151L, 1L, false);
                m2.e("MMKernel.CoreAccount", "getUinFromSharedPreferences get from sp fail", null);
            }
        }
        return numValueOf.intValue();
    }

    public static void o() {
        String strA;
        Object[] objArr = new Object[3];
        j1.i();
        if (j1.b() != null) {
            j1.i();
            strA = rj.v.a(j1.b().h());
        } else {
            strA = "-1";
        }
        objArr[0] = strA;
        boolean z16 = x8.f182599a;
        objArr[1] = new c4();
        objArr[2] = Boolean.valueOf(j1.b().m());
        m2.s("MMKernel.CoreAccount", " HOLD ACCOUNT! uin:%s stack:%s init:%b", objArr);
        f345536s = true;
        j1.i();
        j1.u().f345454a.f(17, 1);
    }

    public static boolean s() {
        String strA;
        if (f345536s) {
            Object[] objArr = new Object[2];
            j1.i();
            if (j1.b() != null) {
                j1.i();
                strA = rj.v.a(j1.b().h());
            } else {
                strA = "-1";
            }
            objArr[0] = strA;
            objArr[1] = Boolean.valueOf(j1.b().m());
            m2.s("MMKernel.CoreAccount", "account holded :%s init:%b", objArr);
        }
        return f345536s;
    }

    public static boolean t() {
        boolean zI = r4.H("system_config_prefs").i("virtual_login_mark", false);
        m2.j("MMKernel.CoreAccount", "[!] isVirtualLogin: %s", Boolean.valueOf(zI));
        return zI;
    }

    public static void v() {
        f345541x = true;
        ol.i iVar = (ol.i) ol.i.f320405g.b();
        iVar.getClass();
        m2.s("MicroMsg.FirstScreenArrangement2", "[!] cancelScheduledBail called.", null);
        ol.g gVar = iVar.f320407b;
        gVar.getClass();
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] PendingActionScheduler.cancelWatchDog called.", null);
        gVar.removeMessages(1);
        gVar.removeMessages(2);
    }

    public static SharedPreferences w() {
        return a3.f181960a.getSharedPreferences("notify_key_pref_settings", 4);
    }

    public void A(i8 i8Var) {
        m2.j("MMKernel.CoreAccount", "UserStatusChange: remove %s", i8Var);
        synchronized (this.f345554l) {
            ((LinkedList) this.f345554l).remove(i8Var);
        }
    }

    public final void C() {
        m2.j("MMKernel.CoreAccount", "changeToNotReady", null);
        this.f345556n = k.NotReady;
        this.f345558p = false;
        fp.e.f232517a = false;
        m2.j("MMKernel.CoreAccount", "mAccountStatus to NotReady", null);
        a3.f181960a.getSharedPreferences(a3.e(), 0).edit().putBoolean("isLogin", false).commit();
        m2.s("MMKernel.CoreAccount", "[arthurdan.AccountNR] account storage reset! uin:%d, resetStack is:%s, resetTime:%s", Integer.valueOf(l.a(f345538u)), f345539v, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.getDefault()).format(new Date()));
    }

    public void D() {
        Boolean boolValueOf = Boolean.valueOf(this.f345558p);
        boolean z16 = x8.f182599a;
        m2.j("MMKernel.CoreAccount", "summerasyncinit setInitializedNotifyAllDone[%b] to true stack[%s]", boolValueOf, new c4());
        this.f345558p = true;
        fp.e.f232517a = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MMKernel.CoreAccount", "summerhardcoder setInitializedNotifyAllDone [%d %d] take[%d]ms, stack[%s]", Long.valueOf(this.f345555m), Long.valueOf(jElapsedRealtime), Long.valueOf(jElapsedRealtime - this.f345555m), new c4());
    }

    public void E(int i16, int i17) {
        if ((this.f345552j == i16 && this.f345553k == i17) ? false : true) {
            this.f345552j = i16;
            this.f345553k = i17;
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new h(this));
        }
    }

    public void a(i8 i8Var) {
        m2.j("MMKernel.CoreAccount", "UserStatusChange: add %s", i8Var);
        synchronized (this.f345554l) {
            if (!((LinkedList) this.f345554l).contains(i8Var)) {
                ((LinkedList) this.f345554l).add(i8Var);
            }
        }
    }

    public void b() {
        if (m() && tg0.g.f364319g.f364321e) {
            m2.j("MMKernel.CoreAccount", "Flush client version.", null);
            b0 b0VarU = j1.u();
            b0VarU.f345460g.w(14, Integer.valueOf(lf.f366626g));
            b0VarU.f345460g.w(93, com.tencent.mm.sdk.platformtools.z.f182632q);
        }
    }

    public void c() {
        if (!m()) {
            throw new nt0.c();
        }
    }

    public j d() {
        String str = (String) j1.u().d().l(274436, null);
        return (x8.K0(str) || "CN".equalsIgnoreCase(str)) ? j.WeiXin : j.WeChat;
    }

    public int h() {
        return l.a(f345538u);
    }

    public String j() {
        return new rj.v(h()).toString();
    }

    public String k() {
        if (!x8.K0(this.f345546d)) {
            return this.f345546d;
        }
        j1.i();
        String str = (String) j1.u().d().l(2, null);
        return str == null ? "" : str;
    }

    public synchronized q3 l() {
        if (this.f345544b == null) {
            this.f345544b = new q3();
        }
        return this.f345544b;
    }

    public boolean m() {
        return this.f345556n == k.AccountHasReady;
    }

    public boolean n() {
        return l.a(f345538u) != 0;
    }

    public void p() {
        if (m()) {
            return;
        }
        synchronized (this.f345545c) {
            if (m()) {
                return;
            }
            try {
                if (vn.w0.s()) {
                    DeviceIdChangeStatStruct deviceIdChangeStatStruct = new DeviceIdChangeStatStruct();
                    deviceIdChangeStatStruct.f53061d = deviceIdChangeStatStruct.b("PreFirstInstallTime", vn.w0.f384968r, true);
                    deviceIdChangeStatStruct.f53062e = deviceIdChangeStatStruct.b("CurFirstInstallTime", vn.w0.d(), true);
                    deviceIdChangeStatStruct.f53063f = deviceIdChangeStatStruct.b("PreAndroidId", vn.w0.f384969s, true);
                    deviceIdChangeStatStruct.f53064g = deviceIdChangeStatStruct.b("CurAndroidId", vn.w0.c(), true);
                    deviceIdChangeStatStruct.f53065h = deviceIdChangeStatStruct.b("PreDeviceModel", vn.w0.f384970t, true);
                    deviceIdChangeStatStruct.f53066i = deviceIdChangeStatStruct.b("CurDeviceModel", vn.w0.m(), true);
                    deviceIdChangeStatStruct.k();
                }
            } catch (Error e16) {
                m2.n("MMKernel.CoreAccount", e16, null, new Object[0]);
            }
            int iA = l.a(f345538u);
            if (iA != 0) {
                this.f345555m = SystemClock.elapsedRealtime();
                boolean z16 = x8.f182599a;
                m2.s("MMKernel.CoreAccount", "auto set up account storage uin: %d, stack: %s", Integer.valueOf(iA), new c4());
                q(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:426:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x01ce A[LOOP:0: B:438:0x01cc->B:439:0x01ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02ca A[Catch: all -> 0x0355, TryCatch #10 {all -> 0x0355, blocks: (B:464:0x02ac, B:466:0x02ca, B:467:0x02d5, B:470:0x02dd, B:472:0x02e3, B:474:0x0307, B:476:0x030b, B:478:0x0327, B:480:0x032e, B:481:0x033f), top: B:708:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x02d5 A[Catch: all -> 0x0355, TryCatch #10 {all -> 0x0355, blocks: (B:464:0x02ac, B:466:0x02ca, B:467:0x02d5, B:470:0x02dd, B:472:0x02e3, B:474:0x0307, B:476:0x030b, B:478:0x0327, B:480:0x032e, B:481:0x033f), top: B:708:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0632 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(boolean r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg0.m.q(boolean):void");
    }

    public void r() throws InterruptedException {
        g6.INSTANCE.h(f6.UNTIL_INVOKE_KERNEL_EXTENSION_BEGIN);
        g2 g2Var = g2.INSTANCE;
        boolean[] zArr = g2Var.f345501e;
        if (!zArr[0]) {
            synchronized (zArr) {
                boolean[] zArr2 = g2Var.f345501e;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    int iQ1 = x8.q1((Integer) j1.u().d().l(14, null));
                    int i16 = lf.f366626g;
                    String str = (String) j1.u().d().l(93, null);
                    if (str == null) {
                        str = "";
                    }
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182632q;
                    boolean zK = j1.u().k();
                    m2.j("MicroMsg.StorageManager", "dispatchCreateCoreDBTable, prev_cv: %s, curr_cv: %s, prev_build_rand_id: %s, curr_build_rand_id: %s, has corrupted DB %s", Integer.valueOf(iQ1), Integer.valueOf(i16), str, str2, Boolean.valueOf(zK));
                    boolean z16 = (iQ1 == i16 && str2.equals(str) && !zK) ? false : true;
                    synchronized (g2Var.f345500d) {
                        g2Var.f345500d[0] = z16;
                    }
                    if (z16) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((zq.e) ((zq.c) zq.g.f(e2.class)).all()).iterator();
                        while (true) {
                            zq.f fVar = (zq.f) it;
                            if (fVar.hasNext()) {
                                arrayList.add(((rd5.t0) rd5.t0.f344539d).a(new d2(g2Var, (zq.q) fVar.next())));
                            } else {
                                try {
                                    break;
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                        ForkJoinPool.managedBlock(new v55.x(arrayList));
                    } else {
                        m2.s("MicroMsg.StorageManager", "dispatchCreateCoreDBTable, not first startup, skip dispatching.", null);
                    }
                }
            }
        }
        j2 j2Var = j2.INSTANCE;
        boolean[] zArr3 = j2Var.f345526d;
        if (!zArr3[0]) {
            synchronized (zArr3) {
                boolean[] zArr4 = j2Var.f345526d;
                if (!zArr4[0]) {
                    zArr4[0] = true;
                    int iQ12 = x8.q1((Integer) j1.u().d().l(14, null));
                    int i17 = lf.f366626g;
                    m2.j("MicroMsg.UpgradeManager", "dispatchClientUpgradedOnDemand, prev_cv: %s, curr_cv: %s", Integer.valueOf(iQ12), Integer.valueOf(i17));
                    if (iQ12 != i17) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it5 = ((zq.e) ((zq.c) zq.g.f(i2.class)).all()).iterator();
                        while (true) {
                            zq.f fVar2 = (zq.f) it5;
                            if (fVar2.hasNext()) {
                                arrayList2.add(((rd5.t0) rd5.t0.f344539d).a(new h2(j2Var, (zq.q) fVar2.next(), iQ12)));
                            } else {
                                try {
                                    break;
                                } catch (InterruptedException unused2) {
                                }
                            }
                        }
                        ForkJoinPool.managedBlock(new v55.x(arrayList2));
                    } else {
                        m2.s("MicroMsg.UpgradeManager", "dispatchClientUpgradedOnDemand, not upgrade, skip dispatching.", null);
                    }
                }
            }
        }
        this.f345557o = true;
        g6.INSTANCE.h(f6.UNTIL_INVOKE_KERNEL_EXTENSION_END);
    }

    public boolean u() {
        return (this.f345552j & 1) != 0;
    }

    public void x(boolean z16) {
        if (!this.f345551i) {
            m2.j("MMKernel.CoreAccount", "no need do account initialized notify.", null);
            return;
        }
        this.f345551i = false;
        Long lValueOf = Long.valueOf(Thread.currentThread().getId());
        boolean z17 = x8.f182599a;
        m2.j("MMKernel.CoreAccount", "summerasyncinit onAccountInitialized tid:%d, stack[%s]", lValueOf, new c4());
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = this.f345549g;
        bVar.f345452f.d();
        bVar.f345451e = new LifecycleScope("AccountScope", bVar, 4);
        this.f345543a.t(this.f345548f);
        if (z16) {
            int[] iArr = ol.a.f320369a;
            c2.b("initializeAccountForActivatedServices-manual_login");
            bv4.n0.e(true, true);
        }
        m2.j("MMKernel.CoreAccount", "summerasyncinit onAccountInitialized run tid[%d] take[%d]ms", Long.valueOf(Thread.currentThread().getId()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        b();
    }

    public void y() {
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new g(this));
    }

    public final void z() {
        String strA = rj.v.a(l.a(f345538u));
        String name = Thread.currentThread().getName();
        boolean z16 = x8.f182599a;
        m2.s("MMKernel.CoreAccount", "account storage release  uin:%s thread:%s stack:%s", strA, name, new c4());
        if (!m()) {
            m2.j("MMKernel.CoreAccount", "Fatal crash error!!! status is not initialized when release(), this callStack is:%s, last reset stack is:%s", c4.b(true), f345539v);
            return;
        }
        b bVar = this.f345549g;
        bVar.f345451e = null;
        bVar.f345452f.e();
        this.f345543a.a();
        Application application = bv4.n0.f18398a;
        Set set = bv4.n0.f18404g;
        ArrayList arrayList = new ArrayList(set.size());
        boolean[] zArr = bv4.n0.f18407j;
        synchronized (zArr) {
            zArr[0] = true;
        }
        synchronized (set) {
            Throwable th6 = new Throwable();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(bv4.n0.f18400c.submit((Callable) new bv4.z((bv4.w) it.next(), th6)));
            }
            bv4.n0.f18405h = false;
        }
        bv4.n0.l(arrayList, true);
        j1.i();
        j1.u().b(null);
        C();
        j1.i();
        j1.u().f345465l.clear();
    }
}
