package rs4;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import tq4.lf;

/* loaded from: classes11.dex */
public class x0 implements n0, w {
    public final Context A;
    public long B;
    public final m0 C;
    public long D;
    public final ps4.b E;

    /* renamed from: a */
    public com.tencent.mm.sandbox.monitor.l f349339a = null;

    /* renamed from: b */
    public final ArrayList f349340b = new ArrayList(1);

    /* renamed from: c */
    public String[] f349341c;

    /* renamed from: d */
    public int f349342d;

    /* renamed from: e */
    public byte[] f349343e;

    /* renamed from: f */
    public byte[] f349344f;

    /* renamed from: g */
    public byte[] f349345g;

    /* renamed from: h */
    public int f349346h;

    /* renamed from: i */
    public String f349347i;

    /* renamed from: j */
    public String f349348j;

    /* renamed from: k */
    public String f349349k;

    /* renamed from: l */
    public int f349350l;

    /* renamed from: m */
    public String[] f349351m;

    /* renamed from: n */
    public yj.m f349352n;

    /* renamed from: o */
    public yj.l f349353o;

    /* renamed from: p */
    public boolean f349354p;

    /* renamed from: q */
    public boolean f349355q;

    /* renamed from: r */
    public int f349356r;

    /* renamed from: s */
    public boolean f349357s;

    /* renamed from: t */
    public String f349358t;

    /* renamed from: u */
    public boolean f349359u;

    /* renamed from: v */
    public int f349360v;

    /* renamed from: w */
    public String f349361w;

    /* renamed from: x */
    public boolean f349362x;

    /* renamed from: y */
    public Intent f349363y;

    /* renamed from: z */
    public Notification f349364z;

    public x0(u0 u0Var) {
        int i16 = lf.f366620a;
        this.f349354p = false;
        this.f349355q = false;
        this.f349357s = false;
        this.f349359u = false;
        this.f349362x = false;
        this.f349363y = null;
        this.f349364z = null;
        this.A = null;
        this.C = new m0(this);
        this.D = -1L;
        this.E = new v0(this);
        this.A = a3.f181960a;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(rs4.x0 r22, int r23, int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs4.x0.j(rs4.x0, int, int):void");
    }

    @Override // rs4.n0
    public void a(int i16, int i17) {
        Iterator it = this.f349340b.iterator();
        while (it.hasNext()) {
            ((n0) it.next()).a(i16, i17);
        }
    }

    @Override // rs4.n0
    public void b(String str) {
        Iterator it = this.f349340b.iterator();
        while (it.hasNext()) {
            ((n0) it.next()).b(str);
        }
    }

    @Override // rs4.n0
    public void c() {
        Iterator it = this.f349340b.iterator();
        while (it.hasNext()) {
            ((n0) it.next()).c();
        }
    }

    @Override // rs4.w
    public boolean d() {
        if (this.f349362x || System.currentTimeMillis() - this.B <= UpdaterService.f181850q) {
            m2.j("MicroMsg.UpdaterManager", "dont stop, because of updateManager.isDownloading() %s / updateManager.getIdleTimestamp() %s / System.currentTimeMillis() - updateManager.getIdleTimestamp() %s", Boolean.valueOf(this.f349362x), Long.valueOf(this.B), Long.valueOf(System.currentTimeMillis() - this.B));
            return true;
        }
        m2.j("MicroMsg.UpdaterManager", "not busy", null);
        return false;
    }

    @Override // rs4.w
    public boolean e(Intent intent) {
        boolean zO = o(intent);
        m2.j("MicroMsg.UpdaterManager", "summerupdate handleCommand(Intent intent) ret need download[%b]", Boolean.valueOf(zO));
        if (zO) {
            m(false);
        }
        return zO;
    }

    @Override // rs4.n0
    public void f() {
        Iterator it = this.f349340b.iterator();
        while (it.hasNext()) {
            ((n0) it.next()).f();
        }
    }

    @Override // rs4.w
    public void g(boolean z16) {
        boolean z17;
        m2.j("MicroMsg.UpdaterManager", "summerupdate setNetStatChanged isWifi %s", Boolean.valueOf(z16));
        m0 m0Var = this.C;
        if (m0Var.f349312g != z16) {
            m0Var.a(true);
            m0Var.f349312g = z16;
        }
        int i16 = this.f349356r;
        if (i16 != 2 || (z17 = this.f349362x)) {
            m2.j("MicroMsg.UpdaterManager", "downloadMode %s downloading %s", Integer.valueOf(i16), Boolean.valueOf(this.f349362x));
            return;
        }
        if (z16) {
            if (o(this.f349363y)) {
                m(true);
            }
        } else if (z17) {
            k();
        }
    }

    @Override // rs4.n0
    public void h(com.tencent.mm.sandbox.monitor.l lVar) {
        Iterator it = this.f349340b.iterator();
        while (it.hasNext()) {
            ((n0) it.next()).h(lVar);
        }
    }

    @Override // rs4.n0
    public void i() {
        Iterator it = this.f349340b.iterator();
        while (it.hasNext()) {
            ((n0) it.next()).i();
        }
    }

    public void k() {
        com.tencent.mm.sandbox.monitor.l lVar = this.f349339a;
        if (lVar != null) {
            this.f349362x = false;
            lVar.cancel();
            this.f349339a = null;
            this.B = System.currentTimeMillis();
            this.C.b();
        }
    }

    public void l(int i16, boolean z16) {
        this.f349355q = z16;
        new q3().postDelayed(new u0(this, i16), 300L);
    }

    public void m(boolean z16) {
        m2.j("MicroMsg.UpdaterManager", "download() isWifiRetry %s", Boolean.valueOf(z16));
        m2.j("MicroMsg.UpdaterManager", "summerupdate download() downloadMode %s downloading %s", Integer.valueOf(this.f349356r), Boolean.valueOf(this.f349362x));
        if (this.f349363y == null) {
            m2.e("MicroMsg.UpdaterManager", "download() haven't handleCommand", null);
            return;
        }
        if (this.f349362x) {
            m2.j("MicroMsg.UpdaterManager", "download() downloading, duplicate download request", null);
            return;
        }
        boolean z17 = true;
        if (!eo.m.c().equals("mounted")) {
            m2.e("MicroMsg.UpdaterManager", "no sdcard.", null);
            r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "system_config_prefs", 0);
            r4Var.getClass();
            r4Var.putLong("recomended_update_ignore", x8.i1() - 86400);
            l(2, true);
            i();
            return;
        }
        int i16 = this.f349356r;
        Context context = this.A;
        if (i16 == 2 && !z16) {
            o0.h(context, 0, 0);
        }
        String strC = com.tencent.mm.sandbox.monitor.l.c(this.f349348j, false);
        m2.j("MicroMsg.UpdaterManager", strC, null);
        if (strC != null) {
            m2.j("MicroMsg.UpdaterManager", "update package already exist.", null);
            l(1, true);
            b(strC);
            if (this.f349356r == 2) {
                String str = this.f349348j;
                String[] strArrC = o0.c();
                if (strArrC != null) {
                    for (String str2 : strArrC) {
                        if (str2.equals(str)) {
                            break;
                        }
                    }
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    return;
                }
                o0.e(this.f349348j, this.f349349k, this.f349347i, this.f349350l, this.f349356r, this.f349342d, this.f349358t);
                return;
            }
            return;
        }
        if (this.f349357s) {
            com.tencent.mm.sandbox.monitor.l lVar = this.f349339a;
            if (lVar != null) {
                try {
                    File file = new File(lVar.d());
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Exception unused) {
                    m2.e("MM.GetUpdatePack", "error in deleteTempFile", null);
                }
            }
            o0.i(context, 11);
        }
        if (this.f349357s || !this.f349354p || this.f349352n == null || this.f349353o == null) {
            if (eo.i.c(this.f349350l)) {
                n();
                return;
            } else {
                m2.e("MicroMsg.UpdaterManager", "SDCard is full", null);
                p();
                return;
            }
        }
        m2.j("MicroMsg.UpdaterManager", "Incresment Update", null);
        o0.i(context, 5);
        if (!eo.i.c(this.f349350l + this.f349353o.f437148e)) {
            p();
            return;
        }
        k();
        int i17 = this.f349353o.f437148e;
        String str3 = this.f349348j;
        int i18 = this.f349342d;
        String str4 = this.f349352n.f437149a + this.f349353o.f437147d;
        yj.l lVar2 = this.f349353o;
        this.f349339a = new g0(i17, str3, i18, str4, lVar2.f437146c, lVar2.f437145b, this.f349356r == 2);
        r();
    }

    public final void n() {
        k();
        m2.j("MicroMsg.UpdaterManager", "downloadFullPack", null);
        o0.i(this.A, 7);
        String[] strArr = this.f349351m;
        if (strArr == null || strArr.length <= 0) {
            this.f349339a = new z(this.f349350l, this.f349348j, this.f349342d, this.f349346h, this.f349343e, this.f349344f, this.f349345g, this.f349341c, this.f349356r == 2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 77L, 1L, true);
        } else {
            this.f349339a = new g0(this.f349350l, this.f349348j, this.f349342d, this.f349351m, this.f349356r == 2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 76L, 1L, true);
        }
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean o(android.content.Intent r19) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs4.x0.o(android.content.Intent):boolean");
    }

    @Override // rs4.w
    public void onDestroy() {
        m2.j("MicroMsg.UpdaterManager", "onDestroy", null);
        if (this.f349362x) {
            return;
        }
        q();
        l(1, true);
    }

    public final void p() {
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "system_config_prefs", 0);
        r4Var.getClass();
        r4Var.putLong("recomended_update_ignore", x8.i1() - 86400).commit();
        l(2, true);
        f();
    }

    public void q() {
        k();
        this.f349360v = 0;
        this.f349361w = null;
        this.f349341c = null;
        int i16 = lf.f366620a;
        this.f349342d = 0;
        this.f349343e = null;
        this.f349344f = null;
        this.f349345g = null;
        this.f349346h = 0;
        this.f349348j = null;
        this.f349350l = 0;
        this.f349347i = null;
        this.f349351m = null;
        this.f349352n = null;
        this.f349353o = null;
        this.f349354p = false;
        this.f349355q = false;
        this.f349356r = 0;
        this.f349357s = false;
        this.f349363y = null;
        this.f349362x = false;
        this.f349364z = null;
        this.D = 0L;
    }

    public final void r() {
        boolean z16;
        if (this.f349356r == 2 && !w4.y(this.A)) {
            o0.d();
            m2.j("MicroMsg.UpdaterManager", "we stop download, when silence and not wifi!", null);
            return;
        }
        int i16 = this.f349356r;
        m0 m0Var = this.C;
        if (i16 == 2) {
            String str = this.f349348j;
            long j16 = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_flowstat_prefs", 4)).getLong(str, 0L);
            m2.j("MicroMsg.UpdateUtil", "getPackFlowStat pack %s, flow %s", str, Long.valueOf(j16));
            if (j16 > m0.f349305h) {
                m2.e("MicroMsg.TrafficStatistic", "overTrafficAlertLine reach traffic alert line!", null);
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                m2.e("MicroMsg.UpdaterManager", "the traffice is overload, not download anymore in silence mode!", null);
                m0Var.b();
                return;
            }
        }
        String str2 = this.f349348j;
        int i17 = this.f349350l;
        m0Var.getClass();
        if (!x8.K0(str2)) {
            if (!str2.equals(m0Var.f349309d)) {
                m0Var.b();
            }
            m2.j("MicroMsg.TrafficStatistic", "pack size: " + i17, null);
            m2.j("MicroMsg.TrafficStatistic", "TRAFFIC_ALERT_LINE before : %s", Long.valueOf(m0.f349305h));
            long jMax = Math.max((long) (i17 * 4), m0.f349305h);
            m0.f349305h = jMax;
            long jMin = Math.min(314572800L, jMax);
            m0.f349305h = jMin;
            m2.j("MicroMsg.TrafficStatistic", "TRAFFIC_ALERT_LINE after : %s", Long.valueOf(jMin));
            if (!m0Var.f349310e) {
                Context context = m0Var.f349311f.A;
                if (context != null) {
                    m0Var.f349312g = w4.y(context);
                }
                m0Var.f349306a.c(30000L, 30000L);
                m0Var.f349310e = true;
                m0Var.f349309d = str2;
            }
        }
        if (this.f349339a != null) {
            l(1, false);
            this.f349362x = true;
            this.f349339a.a(this.E);
            c();
            if (this.f349356r == 2) {
                o0.d();
            }
        }
    }
}
