package nh;

import android.os.BatteryManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import c70.t2;
import com.tencent.mars.comm.NetworkSignalUtil;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import yg.c3;
import yg.d2;
import yg.d3;
import yg.o2;
import yg.x2;

/* loaded from: classes11.dex */
public class w0 extends yg.c1 {

    /* renamed from: z */
    public static c1 f311418z;

    /* renamed from: u */
    public b1 f311419u;

    /* renamed from: v */
    public List f311420v;

    /* renamed from: w */
    public com.tencent.matrix.lifecycle.g f311421w;

    /* renamed from: x */
    public final Runnable f311422x;

    /* renamed from: y */
    public final Runnable f311423y;

    public w0(xg.f0 f0Var, String str) {
        super(f0Var, str);
        this.f311422x = new Runnable() { // from class: nh.w0$$i
            @Override // java.lang.Runnable
            public final void run() {
                w0 w0Var = this.f311429d;
                w0Var.getClass();
                w0Var.f436317i.putBoolean("extra_running_app_task", com.tencent.matrix.lifecycle.owners.f0.d());
            }
        };
        this.f311423y = new x0(this);
        this.f311419u = new b1(this);
    }

    public static d3 L(Class cls, d3 d3Var) {
        if (cls.isAssignableFrom(d3Var.getClass())) {
            return d3Var;
        }
        throw new IllegalStateException("expected " + cls + ", but actual " + d3Var.getClass());
    }

    @Override // yg.c1
    public yg.c1 G() {
        super.G();
        F(j.class);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00c2 A[Catch: all -> 0x01d6, TRY_LEAVE, TryCatch #1 {, blocks: (B:85:0x0031, B:89:0x005c, B:91:0x0067, B:92:0x006f, B:111:0x00a3, B:116:0x00c2, B:112:0x00ac, B:113:0x00b5, B:94:0x0073, B:97:0x007d, B:100:0x0087, B:103:0x0091, B:88:0x004a), top: B:160:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0149  */
    @Override // yg.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.w0.I():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0047  */
    @Override // yg.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public yg.d3 J(java.lang.Class r6) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.w0.J(java.lang.Class):yg.d3");
    }

    @Override // yg.c1
    public c3 K(Class snapshotClass) {
        wg.u uVar;
        Map map = this.f436313e;
        xg.f0 f0Var = this.f436319k;
        c3 c3Var = null;
        if (snapshotClass == k.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var2 = new c3("dev-light", f0Var.f423266f, new dh.u0() { // from class: nh.w0$$a
                @Override // dh.u0
                public final Object apply(Object obj) {
                    c3 c3Var3 = (c3) obj;
                    xg.f0 f0Var2 = this.f311424a.f436319k;
                    if (f0Var2 == null) {
                        return Integer.MIN_VALUE;
                    }
                    int i16 = Settings.System.getInt(f0Var2.d().getContentResolver(), "screen_brightness", Integer.MIN_VALUE);
                    SystemClock.uptimeMillis();
                    int iIntValue = ((Integer) x2.b(Integer.valueOf(i16)).f436542a).intValue();
                    m2.j("Matrix.battery.CompositeMonitors", "onSampling " + c3Var3.f436336g + " " + c3Var3.f436330a + ", val = " + iIntValue, null);
                    return Integer.valueOf(iIntValue);
                }
            });
            ((HashMap) map).put(snapshotClass, c3Var2);
            return c3Var2;
        }
        if (snapshotClass == n.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var3 = new c3("net-radio-sig", f0Var.f423266f, new dh.u0() { // from class: nh.w0$$c
                @Override // dh.u0
                public final Object apply(Object obj) {
                    c3 c3Var4 = (c3) obj;
                    if (this.f311426a.f436319k == null) {
                        return Integer.MIN_VALUE;
                    }
                    long gSMSignalStrength = NetworkSignalUtil.getGSMSignalStrength();
                    SystemClock.uptimeMillis();
                    long jLongValue = ((Long) x2.b(Long.valueOf(gSMSignalStrength)).f436542a).longValue();
                    m2.j("Matrix.battery.CompositeMonitors", "onSampling " + c3Var4.f436336g + " " + c3Var4.f436330a + ", val = " + jLongValue, null);
                    return Long.valueOf(jLongValue);
                }
            });
            ((HashMap) map).put(snapshotClass, c3Var3);
            return c3Var3;
        }
        if (snapshotClass == o.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var4 = new c3("net-wifi-sig", f0Var.f423266f, new dh.u0() { // from class: nh.w0$$d
                @Override // dh.u0
                public final Object apply(Object obj) {
                    c3 c3Var5 = (c3) obj;
                    if (this.f311427a.f436319k == null) {
                        return Integer.MIN_VALUE;
                    }
                    long wifiSignalStrength = NetworkSignalUtil.getWifiSignalStrength();
                    SystemClock.uptimeMillis();
                    long jLongValue = ((Long) x2.b(Long.valueOf(wifiSignalStrength)).f436542a).longValue();
                    m2.j("Matrix.battery.CompositeMonitors", "onSampling " + c3Var5.f436336g + " " + c3Var5.f436330a + ", val = " + jLongValue, null);
                    return Long.valueOf(jLongValue);
                }
            });
            ((HashMap) map).put(snapshotClass, c3Var4);
            return c3Var4;
        }
        if (snapshotClass == m.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var5 = new c3("oppo-thermal", f0Var.f423266f, new w0$$e());
            ((HashMap) map).put(snapshotClass, c3Var5);
            return c3Var5;
        }
        if (snapshotClass == l.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var6 = new c3("oppo-temp", f0Var.f423266f, new w0$$f());
            ((HashMap) map).put(snapshotClass, c3Var6);
            return c3Var6;
        }
        if (snapshotClass == h.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var7 = new c3("batt-currAvg", f0Var.f423266f, new dh.u0() { // from class: nh.w0$$g
                @Override // dh.u0
                public final Object apply(Object obj) {
                    long longProperty;
                    c3 c3Var8 = (c3) obj;
                    try {
                        longProperty = ((BatteryManager) this.f311428a.f436319k.d().getSystemService("batterymanager")).getLongProperty(3);
                    } catch (Exception unused) {
                        longProperty = -1;
                    }
                    SystemClock.uptimeMillis();
                    long jLongValue = ((Long) x2.b(Long.valueOf(longProperty)).f436542a).longValue();
                    m2.j("MicroMsg.battery.MMCompositeMonitors", "onSampling " + c3Var8.f436336g + " " + c3Var8.f436330a + ", val = " + jLongValue, null);
                    return Long.valueOf(jLongValue);
                }
            });
            ((HashMap) map).put(snapshotClass, c3Var7);
            return c3Var7;
        }
        if (snapshotClass == vg.c.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var8 = new c3("batt-voltage", f0Var.f423266f, new w0$$h());
            ((HashMap) map).put(snapshotClass, c3Var8);
            return c3Var8;
        }
        String str = this.f436327s;
        if (("module".equals(str) || "alertThermal".equals(str) || "alertBatt".equals(str) || "dataSampling".equals(str) || "finderFeed".equals(str)) && snapshotClass == yg.r1.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var9 = new c3("batt-curr", f0Var.f423266f, new z0(this));
            ((HashMap) map).put(snapshotClass, c3Var9);
            this.f436317i.putBoolean("extra_batt_curr_rectify", true);
            return c3Var9;
        }
        ((com.tencent.mm.feature.performance.q) ((t2) bv4.n0.c(t2.class))).getClass();
        kotlin.jvm.internal.o.g(snapshotClass, "snapshotClass");
        if (kotlin.jvm.internal.o.b(snapshotClass, vg.f.class) && (uVar = (wg.u) pg.d.d().a(wg.u.class)) != null) {
            c3Var = new c3("gpu-busy", uVar.f391888h.f423266f, com.tencent.mm.feature.performance.p.f63679a);
        }
        if (c3Var == null) {
            return super.K(snapshotClass);
        }
        ((HashMap) map).put(snapshotClass, c3Var);
        return c3Var;
    }

    @Override // yg.c1
    /* renamed from: M */
    public w0 m() {
        w0 w0Var;
        synchronized (this.f311422x) {
            w0Var = new w0(this.f436319k, this.f436327s);
            n(w0Var);
            b1 b1Var = this.f311419u;
            b1 b1Var2 = new b1(b1Var.f311204a);
            ((ArrayList) b1Var2.f311205b).addAll(b1Var.f311205b);
            w0Var.f311419u = b1Var2;
        }
        return w0Var;
    }

    public long N(String str, boolean z16, boolean z17) {
        o2 o2VarT = t(JiffiesMonitorFeature$JiffiesSnapshot.class);
        if (o2VarT == null) {
            vi.j.f("MicroMsg.battery.MMCompositeMonitors", JiffiesMonitorFeature$JiffiesSnapshot.class + " should be metrics to get CpuLoad", new Object[0]);
            return -1L;
        }
        long jLongValue = 0;
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : ((JiffiesMonitorFeature$JiffiesSnapshot) o2VarT.f436476c).f33975h.f436550a) {
            if (threadJiffiesEntry.f33979c.startsWith(str) && (!z17 || !threadJiffiesEntry.f33980d)) {
                jLongValue += ((Long) threadJiffiesEntry.f436542a).longValue();
                if (!z16) {
                    break;
                }
            }
        }
        return jLongValue;
    }

    public boolean O() {
        o2 o2VarT;
        if (this.f436320l == null || (o2VarT = t(bh.g.class)) == null) {
            return false;
        }
        d3 d3Var = o2VarT.f436474a;
        return ((bh.g) d3Var).f15818d != null ? bh.i.p((double) ((((float) ((bh.g) d3Var).f15818d.f15811a) * 1.0f) / ((float) this.f436320l.f423250n)), 2) >= 0.800000011920929d : bh.f.b((bh.g) d3Var, (bh.g) o2VarT.f436475b);
    }

    public boolean P() {
        xg.b bVar = this.f436320l;
        if (bVar != null) {
            long j16 = this.f436317i.getLong("extra_report_during", Math.max(d.f311220m, 10000L));
            if (j16 > 0 && bVar.f423250n > j16) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c2 A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #0 {, blocks: (B:57:0x0031, B:61:0x005c, B:63:0x0065, B:64:0x006f, B:83:0x00a3, B:88:0x00c2, B:84:0x00ac, B:85:0x00b5, B:66:0x0073, B:69:0x007d, B:72:0x0087, B:75:0x0091, B:60:0x004a), top: B:103:0x0031 }] */
    @Override // yg.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.w0.a():void");
    }

    @Override // yg.c1
    public void b() {
        synchronized (this.f311422x) {
            this.f311419u.b();
            super.b();
            this.f311421w = null;
            if (this.f311420v != null) {
                m2.j("MicroMsg.battery.MMCompositeMonitors", hashCode() + " clear DeepBg stat", null);
                ((ArrayList) this.f311420v).clear();
            }
        }
    }

    @Override // yg.c1
    public void c() {
        if (this.f436319k != null && "canary".equals(this.f436327s)) {
            q(new dh.t0() { // from class: nh.w0$$j
                @Override // dh.t0
                public final void accept(Object obj) {
                    final xg.b bVar = (xg.b) obj;
                    final w0 w0Var = this.f311430a;
                    w0Var.getClass();
                    w0Var.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new dh.t0() { // from class: nh.w0$$k
                        @Override // dh.t0
                        public final void accept(Object obj2) {
                            o2 o2Var = (o2) obj2;
                            w0 w0Var2 = w0Var;
                            w0Var2.getClass();
                            if (bVar.c() == 2) {
                                for (int i16 = 0; i16 < ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33975h.f436550a.size(); i16++) {
                                    if (i16 >= 1 && !vs4.c.a() && !v9.f182561c) {
                                        return;
                                    }
                                    JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry = (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33975h.f436550a.get(i16);
                                    HashMap map = (HashMap) w0Var2.f436318j;
                                    if (!map.containsKey(String.valueOf(threadJiffiesEntry.f33978b))) {
                                        long jMax = Math.max(1L, o2Var.f436477d / 60000);
                                        if (jMax < 5 || ((Long) threadJiffiesEntry.f436542a).longValue() / jMax < 3000) {
                                            return;
                                        }
                                        String strA = w0Var2.f436319k.f423264d.A.a(threadJiffiesEntry.f33978b);
                                        if (!TextUtils.isEmpty(strA)) {
                                            map.put(String.valueOf(threadJiffiesEntry.f33978b), strA);
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00c2 A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #1 {, blocks: (B:86:0x0031, B:90:0x005c, B:92:0x0065, B:93:0x006f, B:112:0x00a3, B:117:0x00c2, B:113:0x00ac, B:114:0x00b5, B:95:0x0073, B:98:0x007d, B:101:0x0087, B:104:0x0091, B:89:0x004a), top: B:162:0x0031 }] */
    @Override // yg.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l() {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.w0.l():void");
    }

    @Override // yg.c1
    public String y() {
        return yh.i.c(this);
    }
}
